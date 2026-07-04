
import java.util.*;
import java.io.*;

abstract class Persistence {
    DocumentRender doc;
    public abstract void save();
}

class FileStorage extends Persistence {
    FileStorage(DocumentRender doc){
        this.doc=doc;
    }

    @Override
    public void save(){
        String data = doc.render();
        try{
            FileWriter fw = new FileWriter("Storage.txt",true);
            fw.write(data);
            System.out.println("Data Written Success");
            fw.close();
        }
        catch(Exception e){
            e.printStackTrace();
        }
    }
}

class DBStorage extends Persistence {

    DBStorage(DocumentRender doc){
        this.doc=doc;
    }

    @Override
    public void save(){
        // DB Code
    }

}

class DocumentRender {
    Document doc;

    DocumentRender(Document doc){
        this.doc = doc;
    }

    public String render(){
        String data = "";
        List<DocumentElement> elements = new ArrayList<>(doc.getElements());
        for(DocumentElement e : elements){
            data += e.render()+"\n";
        }
        return data;
    }

}

class Document {
    List<DocumentElement> elements = new ArrayList<>();

    public void addElement(DocumentElement element){
        elements.add(element);
    }

    public List<DocumentElement> getElements(){
        return elements;
    }

}

abstract class DocumentElement {
    public abstract String render();
}

class TextElement extends DocumentElement {
    String Text;

    TextElement(String Text){
        this.Text = Text;
    }
    @Override
    public String render(){
        return Text;
    }
}

class ImageElement extends DocumentElement {
    String image;

    ImageElement(String image){
        this.image=image;
    }

    @Override
    public String render(){
        return "[Image : "+image+" ]";
    }
}



public class Main {
    public static void main(String[] args){

        Document doc = new Document();

        doc.addElement(new TextElement("Hello,This is Text"));
        doc.addElement(new ImageElement("Image.png"));
        doc.addElement(new TextElement("This is text after image"));

        DocumentRender render = new DocumentRender(doc);

        Persistence p = new FileStorage(render);

        p.save();

        System.out.println("Document Edited Successfully");



    }
}