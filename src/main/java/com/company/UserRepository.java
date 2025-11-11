package com.company;


import java.io.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class UserRepository {


    public void saveUser(UserEntity entity) {
        List<UserEntity> list = getList();

        list.add(entity);
        saveList(list);

    }






    private void saveList(List<UserEntity> list) {

        try {
            FileOutputStream fileOutputStream = new FileOutputStream("src/main/java/com/company/user_data.txt");
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(fileOutputStream);
            objectOutputStream.writeObject(list);
            objectOutputStream.close();
        } catch (FileNotFoundException e) {
            System.out.println(e.getMessage());
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }

    }


    private List<UserEntity> getList() {
        try {
            FileInputStream fileInputStream = new FileInputStream("src/main/java/com/company/user_data.txt");
            ObjectInputStream objectInputStream = new ObjectInputStream(fileInputStream);
            List<UserEntity> list = (List<UserEntity>) objectInputStream.readObject();
            objectInputStream.close();
            return list;
        } catch (FileNotFoundException e) {
            System.out.println(e.getMessage());
        } catch (IOException e) {
            System.out.println(e.getMessage());
        } catch (ClassNotFoundException e) {
            System.out.println(e.getMessage());
        }
        return Collections.emptyList();
    }



    {
        List<UserEntity> list1 = getList();
        if (list1.isEmpty()) {
            List<UserEntity> list = new ArrayList<>();
            UserEntity entity = new UserEntity();
            entity.setId( 123L );
            entity.setFullName("Ali Aliyev");
            list.add( entity );
            saveList(list);
        }
    }


}
