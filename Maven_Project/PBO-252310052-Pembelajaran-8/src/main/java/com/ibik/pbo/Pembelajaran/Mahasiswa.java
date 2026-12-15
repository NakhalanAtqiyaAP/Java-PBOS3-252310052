package com.ibik.pbo.Pembelajaran;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class Mahasiswa {
    private final StringProperty npm = new SimpleStringProperty();
    private final StringProperty nama = new SimpleStringProperty();
    private final StringProperty nilai = new SimpleStringProperty();

    public Mahasiswa(String npm, String nama, String nilai) {
        setNpm(npm);
        setNama(nama);
        setNilai(nilai);
    }

    public String getNpm() {
        return npm.get();
    }

    public void setNpm(String value) {
        npm.set(value);
    }

    public StringProperty npmProperty() {
        return npm;
    }

    public String getNama() {
        return nama.get();
    }

    public void setNama(String value) {
        nama.set(value);
    }

    public StringProperty namaProperty() {
        return nama;
    }

    public String getNilai() {
        return nilai.get();
    }

    public void setNilai(String value) {
        nilai.set(value);
    }

    public StringProperty nilaiProperty() {
        return nilai;
    }
}
