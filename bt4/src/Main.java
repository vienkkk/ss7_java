//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    ClassRoom sv1 = new ClassRoom("An");
    ClassRoom sv2 = new ClassRoom("Bình");
    ClassRoom sv3 = new ClassRoom("Chi");

    sv1.contribute(100);
    sv2.contribute(200);
    sv3.contribute(150);

    ClassRoom.viewClassFund();
}
