import java.awt.*;
class HelloGUI extends Frame {
  public HelloGUI() {
    super ("Login Security Ver 1.0");
    Label c1, c2;
    TextField a1, a2;
    Button v1, v2;
    c1 = new Label ("USERNAME");
    c2 = new Label ("PASSWORD");
    a1 = new TextField (10);
    a2 = new TextField (10);
    v1 = new Button("Okay");
    v2 = new Button("Cancel");
    setLayout(new GridLayout(3, 2));
    add(c1);add(a1);
    add(c2);add(a2);
    add(v1);add(v2);
    pack();
    show();
}

 public static void main (String Hans[]) {
  new HelloGUI();
  
  }
}

//type 'javap java.awt.TextField' for cheat codes
//type 'clear' to clean up your terminal
//
