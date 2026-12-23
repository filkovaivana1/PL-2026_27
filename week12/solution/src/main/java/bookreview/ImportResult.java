package bookreview;

// Week 12: what happened to the lines of one import.
// imported: new books added. duplicates: equal to a book already there. failed: lines that could not be read.
public record ImportResult(int imported, int duplicates, int failed) {
}
