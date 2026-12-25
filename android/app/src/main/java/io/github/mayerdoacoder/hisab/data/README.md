# Android data

This package is reserved for Room, DataStore, repositories, network adapters and WorkManager integration. No storage or transport is active yet.

Read shop-scoped local state for the UI. Provide the domain with quantities in the same base unit, preserving an uncounted quantity as absent. Keep database rows, HTTP objects and scheduling out of the domain.

For real writes, require enrollment and authorization. Commit the business changes and their outbox group in one local transaction. Use the same queued sync path online and offline. Never give preview fixtures access to business storage.
