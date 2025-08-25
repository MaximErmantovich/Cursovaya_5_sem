package com.example.cursach.server.TCP;
import com.example.cursach.server.DAO.SessionManager;
import com.example.cursach.server.DTO.CarDTO;
import com.example.cursach.server.DTO.ClientDTO;
import com.example.cursach.server.Entities.*;
import com.example.cursach.server.Entities.Role.RoleType;
import com.example.cursach.server.Servises.*;
import com.example.cursach.server.services.*;

import java.io.*;
import java.net.Socket;
import java.time.LocalDate;
import java.time.Year;
import java.util.List;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import static com.example.cursach.server.Entities.Role.RoleType.*;

public class ClientHandler implements Runnable {
    private Socket clientSocket;
    private ObjectInputStream input;
    private ObjectOutputStream output;
    private RegistrationService registrationService;
    private CarService carService = new CarService();
    private CharacteristicsService characteristicsService =new CharacteristicsService();
    private AuthorizationService authorizationService;
    private WarrantyService warrantyService= new WarrantyService();
    private ServiceService serviceService = new ServiceService();
    private ClientService clientService = new ClientService();
    public ClientHandler(Socket socket) {
        this.clientSocket = socket;
        UserService userService = new UserService();
        this.registrationService = new RegistrationService(userService);
        this.authorizationService = new AuthorizationService();
    }

    @Override
    public void run() {
        try {
            output = new ObjectOutputStream(clientSocket.getOutputStream());
            input = new ObjectInputStream(clientSocket.getInputStream());

            while (true) {
                String command = (String) input.readObject();
                switch (command) {
                    case "REGISTER":
                        handleRegistration();
                        break;
                    case "LOGIN":
                        handleAuthorization();
                        break;
                    case "UPDATE_PROFILE":
                        handleUpdateProfile();
                        break;
                    case "DELETE_ACCOUNT":
                        handleDeleteAccount();
                        break;
                    case "GET_SERVICE_ID":
                        handleGetServiceId();
                        break;
                    case "VIEW_PROFILE":
                        handleViewProfile();
                        break;
                    case "GET_CLIENT":
                        handleGetClients();
                        break;
                    case "ADD_CLIENT":
                        handleAddClient();
                        break;
                    case "UPDATE_CLIENT":
                        handleUpClient();
                        break;
                    case "DELETE_CLIENT":
                        handleDelClient();
                        break;
                    case "LOGOUT":
                        handleLogout();
                        break;
                    case "SEND_MESSAGE":
                        handleSendMessage();
                        break;
                    case "RECEIVE_MESSAGE":
                        handleReceiveMessage();
                        break;
                    case "SUBMIT_TO_REQUEST":
                        handleSubmitTORequest();
                        break;
                    case "ADD_ORDER":
                        handleAddOrder();
                        break;
                    case "GET_SERVICES":
                        handleGetServices();
                        break;
                    case "GET_SERVICES_LIST":
                        handleGetServicesList();
                        break;
                    case "GET_CARS":
                        handleGetCars();
                        break;
                    case "ADD_SERVICE":
                        handleAddService();
                        break;
                    case "DELETE_SERVICE":
                        handleDeleteService();
                        break;
                    case "UPDATE_SERVICE":
                        handleUpdateService();
                        break;
                    case "UPGRADE_TO_VIP":
                        handleUpgradeToVip();
                        break;
                    case "GET_WARRANTY":
                        handleGetWarranty();
                        break;
                    case "DELETE_WARRANTY":
                        handleDeleteWarranty();
                        break;
                    case "UPDATE_WARRANTY":
                        handleUpdateWarranty();
                        break;
                    case "ADD_WARRANTY":
                        handleAddWarranty();
                        break;
                    default:
                        System.out.println("Неизвестная команда: " + command);
                        break;
            }
        }} catch (EOFException e) {
            System.out.println("Клиент отключился");
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            closeResources();
        }
    }

    private void handleGetClients() throws IOException {
        Gson gson = new GsonBuilder()
                .registerTypeAdapter(LocalDate.class, new LocalDateAdapter())
                .create();
        try {
            List<ClientDTO> clientDTOS = clientService.findAllClients(); // Получение данных из БД
            String jsonResponse = gson.toJson(clientDTOS);
            output.writeObject(jsonResponse);
            output.flush();
        } catch (Exception e) {
            e.printStackTrace();
            output.writeObject("[]"); // Возвращаем пустой список в случае ошибки
            output.flush();
        }
    }


    private void handleDelClient() throws IOException, ClassNotFoundException{
        ClientDTO clientDTO = (ClientDTO) input.readObject();
        clientService.deleteClient(clientDTO.getLogin());
        output.writeObject("SUCCESS");
        output.flush();
    }

    private void handleUpClient() throws IOException, ClassNotFoundException{
        ClientDTO UpclientDTO = (ClientDTO) input.readObject();
        clientService.updateClient(UpclientDTO);
        output.writeObject("SUCCESS");
        output.flush();
    }

    private void handleAddClient() throws IOException, ClassNotFoundException {

        ClientDTO NEWclientDTO = (ClientDTO) input.readObject();
        clientService.saveClient(NEWclientDTO);
        output.writeObject("SUCCESS");
        output.flush();
    }

    private void handleGetWarranty() throws IOException{
        Gson gson = new GsonBuilder()
                .registerTypeAdapter(LocalDate.class, new DateAdapter())
                .create();
        try {
            List<Warranty> warranties = warrantyService.findAll(); // Получение данных из БД
            String jsonResponse = gson.toJson(warranties);
            output.writeObject(jsonResponse);
            output.flush();
        } catch (Exception e) {
            e.printStackTrace();
            output.writeObject("[]"); // Возвращаем пустой список в случае ошибки
            output.flush();
        }
    }
    private void handleAddWarranty() throws IOException, ClassNotFoundException {

        Warranty newWarranty = (Warranty) input.readObject();
        warrantyService.save(newWarranty);
        output.writeObject("SUCCESS");
        output.flush();
    }
    private void handleDeleteWarranty() throws IOException, ClassNotFoundException  {
        Warranty service = (Warranty) input.readObject();
        if (service != null) {
            warrantyService.delete(service.getId());
            output.writeObject("SUCCESS");
        } else {
            output.writeObject("ERROR: Услуга не найдена.");
        }
        output.flush();
    }
    private void handleUpdateWarranty() throws IOException, ClassNotFoundException {
        Warranty updatedService = (Warranty) input.readObject();
        //warrantyService serviceService = new ServiceService();
        warrantyService.update(updatedService);
        output.writeObject("SUCCESS");
        output.flush();
    }


    private void handleUpgradeToVip() throws IOException {
        try {
            int clientId = input.readInt(); // Получаем ID клиента
            ClientService clientService = new ClientService();
            clientService.upgradeToVip(clientId);
            output.writeObject("VIP-статус успешно обновлен");
            output.flush();
        } catch (Exception e) {
            output.writeObject("Ошибка обновления VIP-статуса: " + e.getMessage());
            output.flush();
            e.printStackTrace();
        }
    }


    private void handleGetServicesList() throws IOException {
        try {
            List<Service> services = serviceService.findAll(); // Получаем список услуг из базы данных
            output.writeObject(services); // Отправляем список клиенту
            output.flush();
        } catch (Exception e) {
            e.printStackTrace();
            output.writeObject("[]"); // Возвращаем пустой список в случае ошибки
            output.flush();
        }
    }

    private void handleGetCarsList() throws IOException {
        try {
            //User user = UserSession.getUserData(); // Получаем текущего пользователя
            List<Car> cars = carService.findAll(); // Получаем список автомобилей клиента
            output.writeObject(cars); // Отправляем список клиенту
            output.flush();
        } catch (Exception e) {
            e.printStackTrace();
            output.writeObject("[]"); // Возвращаем пустой список в случае ошибки
            output.flush();
        }
    }


    private void handleGetCars() throws IOException{
        Gson gson = new Gson();
        try {
            List<CarDTO> cars = carService.findAllCars();
           // Получение данных из БД
            String jsonResponse = gson.toJson(cars);
            output.writeObject(jsonResponse);
            output.flush();
        } catch (Exception e) {
            e.printStackTrace();
            output.writeObject("[]"); // Возвращаем пустой список в случае ошибки
            output.flush();
        }
    }
    private void handleSubmitTORequest() throws IOException, ClassNotFoundException {
        try {
            Orders order = (Orders) input.readObject(); // Получаем объект заявки
            // Логика для сохранения заявки в базе данных
            OrderService orderService = new OrderService();
            orderService.save(order); // Метод для сохранения заявки

            output.writeObject("SUCCESS"); // Отправляем ответ клиенту
        } catch (Exception e) {
            output.writeObject("ERROR"); // В случае ошибки отправляем ответ
            e.printStackTrace();
        }
    }

    private void handleGetServices() throws IOException {
        Gson gson = new GsonBuilder()
                .registerTypeAdapter(LocalDate.class, new LocalDateAdapter())
                .create();
        try {
            List<Service> services = serviceService.findAll(); // Получение данных из БД
            String jsonResponse = gson.toJson(services);
            output.writeObject(jsonResponse);
            output.flush();
        } catch (Exception e) {
            e.printStackTrace();
            output.writeObject("[]"); // Возвращаем пустой список в случае ошибки
            output.flush();
        }
    }
    private void handleGetServiceId() throws IOException, ClassNotFoundException {
        try {
            String serviceName = (String) input.readObject(); // Получаем название услуги

            // Логика для получения ID услуги из базы данных
            ServiceService serviceService = new ServiceService();
            Integer serviceId = serviceService.getServiceIdByName(serviceName); // Метод для получения ID

            output.writeObject(serviceId); // Отправляем ID обратно клиенту
        } catch (Exception e) {
            output.writeObject(null); // В случае ошибки возвращаем null
            e.printStackTrace();
        }
    }

    private void handleAddOrder() {
    }


    private void handleAddService() throws IOException, ClassNotFoundException {
        Service newService = (Service) input.readObject();
        ServiceService serviceService = new ServiceService();
        serviceService.save(newService);
        output.writeObject("SUCCESS");
        output.flush();
    }
    private void handleDeleteService() throws IOException, ClassNotFoundException  {
        Service service = (Service) input.readObject();
        if (service != null) {
            serviceService.deleteService(service);
            output.writeObject("SUCCESS");
        } else {
            output.writeObject("ERROR: Услуга не найдена.");
        }
        output.flush();
    }
    private void handleUpdateService() throws IOException, ClassNotFoundException {
        Service updatedService = (Service) input.readObject();
        ServiceService serviceService = new ServiceService();
        serviceService.update(updatedService);
        output.writeObject("SUCCESS");
        output.flush();
    }


    private void handleReceiveMessage() {
    }

    private void handleSendMessage() {
    }

    private void handleLogout() {

    }
    private void handleRegistration() throws IOException, ClassNotFoundException {
        Gson gson = new GsonBuilder()
        .registerTypeAdapter(LocalDate.class, new LocalDateAdapter())
        .create();
        try {
        String personJson = (String) input.readObject();
        String userJson = (String) input.readObject();

        Person person = gson.fromJson(personJson, Person.class);
        User user = gson.fromJson(userJson, User.class);
        RoleType roleType = CLIENT;

        // Создание объекта Role
        Client client = new Client();
        Role role = new Role();
        role.setRole(roleType.CLIENT);
        // Регистрация клиента
        Response result = registrationService.registerClient(person, user, client, role);
        // Сериализация результата
        String resultJson = gson.toJson(result);
        output.writeObject(resultJson);
        output.flush();
        } catch (Exception e) {
            Response errorResult = new Response(false, "Ошибка регистрации");
        String errorJson = gson.toJson(errorResult);
        output.writeObject(errorJson);
        output.flush();
        e.printStackTrace();
        }
    }
    private void handleAuthorization() throws IOException, ClassNotFoundException {
    try {
        User user = (User) input.readObject();
        String sessionId = authorizationService.authorization(user);

        if (sessionId != null) {
            User authenticatedUser = SessionManager.getUserBySessionId(sessionId);
            output.writeObject(sessionId); // Отправляем sessionId
            output.writeObject(authenticatedUser); // Отправляем объект User
        } else {
            output.writeObject(null);
            output.writeObject(null);
        }
        output.flush();
    } catch (Exception e) {
        output.writeObject(null);
        output.writeObject(null);
        output.flush();
        e.printStackTrace();
    }
}
    private void handleUpdateProfile() throws IOException, ClassNotFoundException {
        try {
            User updatedUser = (User) input.readObject();

            // Обновление данных в базе
            UserService userService = new UserService();
            userService.update(updatedUser);

            output.writeObject("SUCCESS");
        } catch (Exception e) {
            output.writeObject("ERROR");
            e.printStackTrace();
        }
    }
    private void handleDeleteAccount() throws IOException, ClassNotFoundException{
        try {
            User deletedUser = (User) input.readObject();
            // Обновление данных в базе
            UserService userService = new UserService();
            userService.delete(deletedUser.getId());
            output.writeObject("SUCCESS");
        } catch (Exception e) {
            output.writeObject("ERROR");
            e.printStackTrace();
        }
    }
    private void handleViewProfile() {
        // Логика просмотра профиля
        System.out.println("Handling profile view...");
    }
    private void closeResources() {
        try {
            if (output != null) output.close();
            if (input != null) input.close();
            if (clientSocket != null) clientSocket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}