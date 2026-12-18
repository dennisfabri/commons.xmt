# The XStream instance is a public static field

## Finding

`public static XStream xstream` (`VersionedDocument.java:51`) is reassigned by JAuswertung before every read and write
(`IOUtils.java:102,160`). The security allowlist therefore depends on the caller remembering to set it, and two formats
cannot be handled at the same time. Every migrate step is invoked on a fresh instance of the leaf class.

Found by the architecture review of 2026-12-18.

## Suggested approach

Instance-based entry points (`fromXML(xml, xstream)`, `toBean(xstream)`), with the static field kept as a deprecated
default; JAuswertung follows in one commit. Related in JAuswertung: `docs/chores/replace-commons-xmt.md`.

## Done when

JAuswertung passes its XStream on each call and no longer assigns the static field.
