
 // Nome: Marcos de sousa vieira junior

int buscarDuplicado(String[] medicamento, int cadastros, String pesquisa){

    for(int i = 0; i < cadastros; i++){
        if(pesquisa.equalsIgnoreCase(medicamento[i])){
            return 1;
        }
    }

    return 0;
}


int cadastrarMedicamentos(String[] medicamento, int[] quantidade, int cadastros){

    if(cadastros == 20){
        IO.println("Limite de medicamentos atingido.");
        return cadastros;
    }

    int quantidadeCadastro = 0;

    while(quantidadeCadastro < 1 || quantidadeCadastro > (20 - cadastros)){
        IO.println("Quantos medicamentos deseja cadastrar?");
        quantidadeCadastro = Integer.parseInt(IO.readln());

        if(quantidadeCadastro < 1 || quantidadeCadastro > (20 - cadastros)){
            IO.println("Quantidade invalida. Tente novamente.");
        }
    }

    for(int i = 0; i < quantidadeCadastro; i++){

        int nomeValido = 0;

        while(nomeValido == 0){

            IO.println("Diga o nome do medicamento:");
            medicamento[cadastros] = IO.readln();

            if(medicamento[cadastros].equals("")){
                IO.println("O nome nao pode ficar vazio.");
            }else{

                int duplicado = buscarDuplicado(medicamento, cadastros, medicamento[cadastros]);

                if(duplicado == 1){
                    IO.println("Medicamento ja cadastrado. Tente novamente.");
                }else{
                    nomeValido = 1;
                }
            }
        }

        int limite = 0;

        while(limite == 0){

            IO.println("Diga a quantidade do medicamento:");
            quantidade[cadastros] = Integer.parseInt(IO.readln());

            if(quantidade[cadastros] >= 0 && quantidade[cadastros] <= 500){

                limite = 1;
                cadastros++;

            }else{
                IO.println("Quantidade invalida. Digite entre 0 e 500.");
            }
        }
    }

    return cadastros;
}


void ordenarMedicamentos(String[] medicamento, int[] quantidade, int cadastros){

    for(int i = 0; i < cadastros; i++){
        for(int j = i + 1; j < cadastros; j++){

            if(medicamento[i].compareToIgnoreCase(medicamento[j]) > 0){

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


void listarMedicamentos(String[] medicamento, int[] quantidade, int cadastros){

    IO.println("-------------Lista medicamentos---------------");
    IO.println("----NOME--------QUANTIDADE--------SITUACAO----");

    if(cadastros == 0){
        IO.println("Nenhum medicamento cadastrado.");
    }

    for(int i = 0; i < cadastros; i++){

        if(quantidade[i] < 10){
            IO.println(medicamento[i] + "   " + quantidade[i] + "       Repor Estoque");
        }else{
            IO.println(medicamento[i] + "   " + quantidade[i] + "       Disponivel");
        }
    }
}


int pesquisarMedicamento(String[] medicamento, int cadastros, String pesquisa){

    int inicio = 0;
    int fim = cadastros - 1;

    while(inicio <= fim){

        int meio = (inicio + fim) / 2;

        int comparacao = pesquisa.compareToIgnoreCase(medicamento[meio]);

        if(comparacao == 0){
            return meio;
        }

        if(comparacao > 0){
            inicio = meio + 1;
        }else{
            fim = meio - 1;
        }
    }

    return -1;
}


void main(){

    String[] medicamento = new String[20];
    int[] quantidade = new int[20];

    int escolha = 0;
    int cadastros = 0;

    while(escolha != 4){

        IO.println("=== MENU PRINCIPAL: ESTOQUE DA FARMACIA ===");
        IO.println("1 - Cadastrar Medicamentos e Quantidades");
        IO.println("2 - Exibir Lista de Medicamentos");
        IO.println("3 - Buscar Medicamento");
        IO.println("4 - Sair");
        IO.println("Escolha uma opcao:");

        escolha = Integer.parseInt(IO.readln());

        if(escolha == 1){

            cadastros = cadastrarMedicamentos(medicamento, quantidade, cadastros);

            ordenarMedicamentos(medicamento, quantidade, cadastros);
        }

        else if(escolha == 2){

            listarMedicamentos(medicamento, quantidade, cadastros);
        }

        else if(escolha == 3){

            if(cadastros == 0){
                IO.println("Nenhum medicamento cadastrado.");
            }else{

                IO.println("Escreva o nome do medicamento:");
                String pesquisa = IO.readln();

                int encontrado = pesquisarMedicamento(medicamento, cadastros, pesquisa);

                if(encontrado != -1){

                    IO.println("----------Medicamento encontrado-----------");
                    IO.println("Indice: " + (encontrado + 1));
                    IO.println("Nome: " + medicamento[encontrado]);
                    IO.println("Quantidade: " + quantidade[encontrado]);

                    if(quantidade[encontrado] < 10){
                        IO.println("Situacao: Repor Estoque");
                    }else{
                        IO.println("Situacao: Disponivel");
                    }

                }else{
                    IO.println("Medicamento nao consta no estoque.");
                }
            }
        }

        else if(escolha != 4){
            IO.println("Opcao invalida. Tente novamente.");
        }
    }

    IO.println("Sistema encerrado.");
}
