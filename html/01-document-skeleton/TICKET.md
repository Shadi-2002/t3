# TICKET-01: Document Skeleton

**Story:** As a browser, I need a valid, well-formed HTML document so I can parse
and render it in standards mode.

## Acceptance criteria

- [ ] `index.html` opens in a browser and shows a heading and a paragraph about you
- [ ] Page declares the document type (standards mode, not quirks mode)
- [ ] Root element declares the page language
- [ ] `<head>` contains: character encoding, viewport meta, and a `<title>`
- [ ] Zero errors on the W3C validator

## Why questions (answer in your PR description)

1. What happens if the doctype is missing? Look up "quirks mode".
2. Why must `<meta charset>` appear early in `<head>`?
3. What is the difference between content in `<head>` and content in `<body>`?
4. Who reads the `lang` attribute? (Hint: not only humans.)
5. Is `<title>` visible on the page? Where does it appear?

## Definition of done

Commit `index.html`, push, then ask for review.
