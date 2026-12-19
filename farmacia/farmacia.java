void cadastrarMedicamentos(String[] medicamento, int[] quantidade, int cadastros){
int limite = 0;
int nomeValido = 0;

while (nomeValido == 0) {
    IO.println("Diga o nome do medicamento:");
    medicamento[cadastros] = IO.readln();

    int duplicado = 0;

    for (int i = 0; i < cadastros; i++) {
        if (medicamento[cadastros].equalsIgnoreCase(medicamento[i])) {
            duplicado = 1;
        }
    }

    if (duplicado == 1) {
        IO.println("Medicamento já cadastrado Tente novamente.");
    } else {
        nomeValido = 1;
    }
}
cadastros = cadastros + 1;
while(limite == 0){
IO.println("Diga a quantidade do medicamento:");
quantidade[cadastros]  = Integer.parseInt(IO.readln()); 
    if(quantidade[cadastros]<=500){
        limite = 1;
    }else{
        IO.println("Qantidade exede 500 unidades tente novamente");
    }
    
}

}
void ordenarMedicamentos(){

String[] medicamento = new String[20];
int[] quantidade = new int[20];   

    for (int i=0;i<medicamento.length;i++){
        for(int j = i+1;j<medicamento.length;j++){
            if(medicamento[i].compareTo(medicamento[j])>0){
                String auxiliar = medicamento[i];
                medicamento[i] = medicamento[j];
                medicamento[j] = auxiliar;

                int auxiliarQuant = quantidade[i];
                quantidade[i] = quantidade[j];
                quantidade[j] = auxiliarQuant;


            }
        }
    }

}

void listarMedicamentos(){

}


void main(){

    String[] medicamento = new String[20];
    int[] quantidade = new int[20];
    String[] situacao = new String[3];

    int escolha = 0;

    int cadastros = 0;

while(escolha != 4){
    IO.println("=== MENU PRINCIPAL: ESTOQUE DA FARMÁCIA ===");
    IO.println("1 - Cadastrar Medicamentos e Quantidades");
    IO.println("2 - Exibir Lista de Medicamentos");
    IO.println("3 - Buscar Medicamento");
    IO.println("4 - Sair");
    IO.println("Escolha uma opção:");

    escolha = Integer.parseInt(IO.readln());
    if (escolha == 1){
        cadastrarMedicamentos(medicamento,quantidade,cadastros);
    }
    cadastros++;
}

}
