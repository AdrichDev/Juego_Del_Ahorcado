package com.hotmail.achozas9;

public class Horcas {
    private String horca1;
    private String horca2;
    private String horca3;
    private String horca4;
    private String horca5;
    private String horca6;
    private String horca7;
    private Palabra palabra;

    public Horcas(Palabra palabra) {
        this.palabra = palabra;
    }

    public void pintaHorcas(){
        switch (palabra.getVidasTotales()){
            case 0 -> System.out.println("""
              +-------+
              |      [|]
              O      [|]
             /|\\     [|]
             / \\     [|]
                     [|]
                     [|]
         ##################
         ------------------------------------""");
            case 1 -> System.out.println("""
              +-------+
              |      [|]
              O      [|]
             /|\\     [|]
             /       [|]
                     [|]
                     [|]
         ##################
         ------------------------------------""");
            case  2 -> System.out.println("""
              +-------+
              |      [|]
              O      [|]
             /|\\     [|]
                     [|]
                     [|]
                     [|]
         ##################
         ------------------------------------""");
            case 3 -> System.out.println("""
              +-------+
              |      [|]
              O      [|]
             /|      [|]
                     [|]
                     [|]
                     [|]
         ##################
         ------------------------------------""");
            case 4 -> System.out.println("""
              +-------+
              |      [|]
              O      [|]
              |      [|]
                     [|]
                     [|]
                     [|]
         ##################
         ------------------------------------""");
            case 5 -> System.out.println("""
              +-------+
              |      [|]
              O      [|]
                     [|]
                     [|]
                     [|]
                     [|]
         ##################
         ------------------------------------""");
            case 6 -> System.out.println("""
              +-------+
              |      [|]
                     [|]
                     [|]
                     [|]
                     [|]
                     [|]
         ##################
         ------------------------------------""");
            case 7 -> System.out.println("""
                    Genial, aún no has perdido vidas \uD83D\uDE0A, sigue así!!
                        ------------------------------------
                    """);
        }
    }
}

