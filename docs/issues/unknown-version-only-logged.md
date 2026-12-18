# A file version without migration is only logged

## Problem

When `MigrationHelper.migrate` finds no `migrateN` method for the version of a document (`MigrationHelper.java:133-136`),
it logs a warning (with the logger name `com.pmease.commons.bmt.MigrationHelper`), runs no migration and still
unmarshals. A file written by a newer JAuswertung is therefore not recognised as newer than the program: it fails with an
unrelated XStream error or loads partially.

Found by the architecture review of 2026-12-18.

## Proposal

Throw a specific exception that carries the version of the file and the newest known version, so JAuswertung can say
that the file was created with a newer version.

## Acceptance criteria

- Reading a document whose version is above the newest migration throws that exception (test).
