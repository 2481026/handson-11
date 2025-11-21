package latihan4_isp.bad;

// FAT INTERFACE - Interface yang terlalu besar
// Memaksa semua document type untuk implement semua method
// Padahal tidak semua document butuh semua capability
public interface Document {

    // Capability 1: Reading (semua document butuh)
    void read();

    // Capability 2: Editing (hanya Word & Spreadsheet butuh)
    void edit(String content);

    // Capability 3: Printing (PDF, Word, Spreadsheet butuh, Image tidak)
    void print();

    // Capability 4: Calculate (hanya Spreadsheet butuh)
    void calculate(String formula);

    // Capability 5: Resize (hanya Image butuh)
    void resize(int width, int height);
}

class PdfDocument implements Document {

    @Override
    public void read() {
        System.out.println("PDF: Membaca dokumen.");
    }

    @Override
    public void edit(String content) {
        throw new UnsupportedOperationException("PDF tidak mendukung fungsionalitas pengeditan.");
    }

    @Override
    public void print() {
        System.out.println("PDF: Mencetak dokumen.");
    }

    @Override
    public void calculate(String formula) {
        throw new UnsupportedOperationException("PDF tidak mendukung fungsionalitas perhitungan.");
    }

    @Override
    public void resize(int width, int height) {
        throw new UnsupportedOperationException("PDF tidak mendukung fungsionalitas resize.");
    }
}

class ImageDocument implements Document {

    @Override
    public void read() {
        System.out.println("Image: Membaca file gambar.");
    }

    @Override
    public void edit(String content) {
        throw new UnsupportedOperationException("Image tidak mendukung fungsionalitas pengeditan konten teks.");
    }

    @Override
    public void print() {
        throw new UnsupportedOperationException("Image tidak mendukung fungsionalitas pencetakan.");
    }

    @Override
    public void calculate(String formula) {
        throw new UnsupportedOperationException("Image tidak mendukung fungsionalitas perhitungan.");
    }

    @Override
    public void resize(int width, int height) {
        System.out.println("Image: Mengubah ukuran menjadi " + width + "x" + height);
    }
}