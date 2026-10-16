# HTML Learning Track

HTML is the contract between your backend and the browser: every API response you
render, every form that POSTs to Express, every React component — it all ends as HTML.

## Roadmap (one module ≈ one sprint ticket)

| # | Module | Core concept | Backend link |
|---|--------|--------------|--------------|
| 01 | Document skeleton | `<!doctype>`, `<html>`, `<head>`, `<body>`, metadata | What `res.send()` must return |
| 02 | Text semantics | headings, `p`, lists, `strong`/`em` | Accessibility, SEO |
| 03 | Links & media | `a`, `img`, relative vs absolute paths | Static file serving (`express.static`) |
| 04 | Semantic layout | `header`, `nav`, `main`, `section`, `article`, `footer` | Component boundaries in React |
| 05 | Tables | `table`, `thead`, `tbody`, `th scope` | Rendering DB query results |
| 06 | Forms | `form action/method`, `input`, `label`, `name` | HTTP request bodies, validation |
| 07 | Capstone | Multi-page site + form posting to a Node endpoint | End-to-end request flow |

## Rules

- You write the code. Starter files contain `TODO` comments only.
- Every PR must answer the "Why" questions in the ticket.
- Validate with https://validator.w3.org/#validate_by_input before marking done.
