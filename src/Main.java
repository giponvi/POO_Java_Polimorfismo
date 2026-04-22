void main() {
    Mamifero m = new Mamifero();
    Reptil r = new Reptil();
    Peixe p = new Peixe();
    Aves a = new Aves();
    System.out.println("---Mamifero---");
    m.setPeso(35.3f);
    m.setCorPelo("Marrom");
    m.alimentar();
    m.locomover();
    m.emitirSom();
    System.out.println("---Reptil---");
    r.alimentar();
    r.locomover();
    r.emitirSom();
    r.setCorEscama("Verde");
    System.out.println("---Peixe---");
    p.alimentar();
    p.locomover();
    p.emitirSom();
    p.setCorEscama("Azul");
    p.soltarBolha();
    System.out.println("---Ave---");
    a.construirNinho();
    a.alimentar();
    a.locomover();
    a.emitirSom();
}
