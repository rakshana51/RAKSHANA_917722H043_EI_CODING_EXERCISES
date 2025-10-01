# Bridge Pattern – Document Generation Tool

## Problem
We want to generate documents (Report, Invoice) in different formats (PDF, HTML, Word). A naive design would need multiple class combinations (ReportPDF, ReportHTML, InvoicePDF, etc.), leading to class explosion.

## Pattern
We use the **Bridge Pattern**, which separates abstraction (Document type) from implementation (Format).

## Implementation
- `Document` (abstract) represents high-level documents.
- `Report`, `Invoice` extend `Document`.
- `Format` interface implemented by `PDFFormat`, `HTMLFormat`, `WordFormat`.
- `Main` lets user mix and match documents with formats dynamically.

## Benefits
- Avoids combinatorial explosion of classes.
- Allows independent extension of `Document` types and `Format` types.
- Increases flexibility for document generation.
