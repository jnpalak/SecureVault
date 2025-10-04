package model;

public class Data
{
    private String filename;
    private String email;
    private int id;
    private String path;

    public Data(int id,String filename,String path)
    {
        this.id=id;
        this.filename = filename;
        this.path=path;
    }

    public Data(String email, String filename, int id, String path)
    {
        this.email = email;
        this.filename=filename;
        this.id=id;
        this.path=path;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getFilename() {
        return filename;
    }

    public void setFilename(String filename) {
        this.filename = filename;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }
}
