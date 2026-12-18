# User files are parsed with an unhardened XML reader

## Problem

`VersionedDocument` (`VersionedDocument.java:49`) parses with `private static SAXReader reader = new SAXReader()`:
DOCTYPE declarations and external entities are allowed. JAuswertung's `IOUtils.fromXML` feeds every `.wk`, `.rwe`,
`.def` and `.vs` through it, and these files are exchanged between clubs. A crafted file can make the program resolve
external entities (read local files, open network connections) when it is opened. alphatimer rejects any DOCTYPE in its
own readers. No exploit was attempted.

Found by the architecture review of 2026-12-18.

## Proposal

Configure the reader with `disallow-doctype-decl` (or use `SAXReader.createDefault()` and disable entity resolution).

## Acceptance criteria

- A document with a DOCTYPE or an external entity is rejected (test).
- JAuswertung's `CompatibilityTest` stays green against the installed library.
