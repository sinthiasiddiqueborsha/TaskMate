package com.smarttask.app.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

@Database(
    entities = [TaskEntity::class, SubtaskEntity::class, CategoryEntity::class, TaskReminderEntity::class],
    version = 5,
    exportSchema = true
)
abstract class TaskDatabase : RoomDatabase() {

    abstract fun taskDao(): TaskDao
    abstract fun subtaskDao(): SubtaskDao
    abstract fun categoryDao(): CategoryDao
    abstract fun reminderDao(): TaskReminderDao

    companion object {
        @Volatile
        private var INSTANCE: TaskDatabase? = null

        const val DATABASE_NAME = "smarttask_db"

        val MIGRATION_1_2 = object : Migration(1, 2) {
            override fun migrate(db: SupportSQLiteDatabase) {
                // 1. Create subtasks table
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS `subtasks` (
                        `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
                        `parent_task_id` INTEGER NOT NULL,
                        `title` TEXT NOT NULL,
                        `is_completed` INTEGER NOT NULL DEFAULT 0,
                        `priority` INTEGER NOT NULL DEFAULT 1,
                        `due_date_time` INTEGER,
                        `position` INTEGER NOT NULL DEFAULT 0,
                        FOREIGN KEY(`parent_task_id`) REFERENCES `tasks`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE
                    )
                    """.trimIndent()
                )
                db.execSQL("CREATE INDEX IF NOT EXISTS `index_subtasks_parent_task_id` ON `subtasks` (`parent_task_id`)")

                // 2. Create categories table
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS `categories` (
                        `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
                        `name` TEXT NOT NULL,
                        `color_hex` TEXT NOT NULL DEFAULT '#4F46E5',
                        `icon_name` TEXT,
                        `is_default` INTEGER NOT NULL DEFAULT 0
                    )
                    """.trimIndent()
                )

                // 3. Pre-populate default categories
                db.execSQL("INSERT OR IGNORE INTO `categories` (`id`, `name`, `color_hex`, `icon_name`, `is_default`) VALUES (1, 'Work', '#4F46E5', 'ic_work', 1)")
                db.execSQL("INSERT OR IGNORE INTO `categories` (`id`, `name`, `color_hex`, `icon_name`, `is_default`) VALUES (2, 'Personal', '#7C3AED', 'ic_personal', 1)")
                db.execSQL("INSERT OR IGNORE INTO `categories` (`id`, `name`, `color_hex`, `icon_name`, `is_default`) VALUES (3, 'Study', '#0284C7', 'ic_study', 1)")
                db.execSQL("INSERT OR IGNORE INTO `categories` (`id`, `name`, `color_hex`, `icon_name`, `is_default`) VALUES (4, 'Shopping', '#DB2777', 'ic_shopping', 1)")
                db.execSQL("INSERT OR IGNORE INTO `categories` (`id`, `name`, `color_hex`, `icon_name`, `is_default`) VALUES (5, 'Health', '#16A34A', 'ic_health', 1)")
                db.execSQL("INSERT OR IGNORE INTO `categories` (`id`, `name`, `color_hex`, `icon_name`, `is_default`) VALUES (6, 'Other', '#64748B', 'ic_other', 1)")
            }
        }

        val MIGRATION_2_3 = object : Migration(2, 3) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("ALTER TABLE `tasks` ADD COLUMN `recurrence_type` TEXT NOT NULL DEFAULT 'NONE'")
                db.execSQL("ALTER TABLE `tasks` ADD COLUMN `recurrence_interval` INTEGER NOT NULL DEFAULT 1")
                db.execSQL("ALTER TABLE `tasks` ADD COLUMN `recurrence_days_of_week` TEXT DEFAULT NULL")

                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS `task_reminders` (
                        `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
                        `task_id` INTEGER NOT NULL,
                        `trigger_time_millis` INTEGER NOT NULL,
                        `label` TEXT,
                        `is_fired` INTEGER NOT NULL DEFAULT 0,
                        FOREIGN KEY(`task_id`) REFERENCES `tasks`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE
                    )
                    """.trimIndent()
                )
                db.execSQL("CREATE INDEX IF NOT EXISTS `index_task_reminders_task_id` ON `task_reminders` (`task_id`)")
            }
        }

        val MIGRATION_3_4 = object : Migration(3, 4) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("ALTER TABLE `tasks` ADD COLUMN `alarm_lead_mins` INTEGER NOT NULL DEFAULT 15")
                db.execSQL("ALTER TABLE `tasks` ADD COLUMN `alarm_repeat_interval_mins` INTEGER NOT NULL DEFAULT 5")
                db.execSQL("ALTER TABLE `tasks` ADD COLUMN `alarm_snooze_mins` INTEGER NOT NULL DEFAULT 15")
            }
        }

        val MIGRATION_4_5 = object : Migration(4, 5) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("ALTER TABLE `tasks` ADD COLUMN `location_name` TEXT DEFAULT NULL")
                db.execSQL("ALTER TABLE `tasks` ADD COLUMN `latitude` REAL DEFAULT NULL")
                db.execSQL("ALTER TABLE `tasks` ADD COLUMN `longitude` REAL DEFAULT NULL")
            }
        }

        fun getInstance(context: Context): TaskDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    TaskDatabase::class.java,
                    DATABASE_NAME
                )
                .addMigrations(MIGRATION_1_2, MIGRATION_2_3, MIGRATION_3_4, MIGRATION_4_5)
                .fallbackToDestructiveMigrationOnDowngrade()
                .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
