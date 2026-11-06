package uk.ac.westminster.products_api;

public class DigitalProduct {
    private String downloadUrl;
    private double fileSizeMB;

    // no-arg constructor: Jackson needs this for POST requests
    public DigitalProduct() {
    }


    public DigitalProduct(Long id, String name, double price,
                          String downloadUrl, double fileSizeMB) {
        super(id, name, price);   // must be the first line
        this.downloadUrl = downloadUrl;
        this.fileSizeMB = fileSizeMB;
    }

    public String getDownloadUrl() {
        return downloadUrl;
    }

    public double getFileSizeMB() {
        return fileSizeMB;
    }
}
