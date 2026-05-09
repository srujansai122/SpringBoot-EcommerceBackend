package com.microservices.Ecommerce.Service;

import com.microservices.Ecommerce.dtos.AddressDTO;
import com.microservices.Ecommerce.dtos.UserRequest;
import com.microservices.Ecommerce.dtos.UserResponse;
import com.microservices.Ecommerce.model.Address;
import com.microservices.Ecommerce.model.User;
import com.microservices.Ecommerce.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    UserRepository userRepository;
    ;
    public List<UserResponse> getAllusers(){
        List<User> userList= userRepository.findAll();
        return userList.stream().map( this::mapToUserResponse).toList();
    }

    public UserResponse mapToUserResponse(User user)
    {
        UserResponse userResponse=new UserResponse();
        userResponse.setId(user.getId().toString());
        userResponse.setFirstName(user.getFirstName());
        userResponse.setLastName(user.getLastName());
        userResponse.setEmail(user.getEmail());
        userResponse.setPhone(user.getPhone());
        userResponse.setRole(user.getRole());

        if(user.getAddress()!=null)
        {
            AddressDTO addressDTO=new AddressDTO();
            addressDTO.setCity(user.getAddress().getCity());
            addressDTO.setPincode(user.getAddress().getPincode());
            addressDTO.setStreet(user.getAddress().getStreet());
            addressDTO.setState(user.getAddress().getState());
            addressDTO.setCountry(user.getAddress().getCountry());
            userResponse.setAddress(addressDTO);
        }
        return userResponse;
    }

    public UserResponse createUser(UserRequest userRequest)
    {
        // coverting dto to model
        User user=new User();
        user.setFirstName(userRequest.getFirstName());
        user.setLastName(userRequest.getLastName());
        user.setEmail(userRequest.getEmail());
        user.setPhone(userRequest.getPhone());

        if(userRequest.getAddress()!=null)
        {
            Address address=new Address();
            address.setStreet(userRequest.getAddress().getStreet());
            address.setCountry(userRequest.getAddress().getCountry());
            address.setState(userRequest.getAddress().getState());
            address.setCity(userRequest.getAddress().getCity());
            address.setPincode(userRequest.getAddress().getPincode());
            user.setAddress(address);
        }

        User savedUser=userRepository.save(user);
//      converting model to dto
        return mapToUserResponse(savedUser);
    }

    public UserResponse getUserById(Long id)
    {
        Optional<User> optionalUser=userRepository.findById(id);
        if(optionalUser.isPresent())
            return  mapToUserResponse(optionalUser.get());
        return  null;
    }

    public UserResponse updateUser(Long id,UserRequest userRequest)
    {
       User userInDb= userRepository.findById(id).orElse(null);
       if(userInDb==null)
           return null;
//     converting dto to user model (existed user)
       userInDb.setFirstName(userRequest.getFirstName());
       userInDb.setLastName(userRequest.getLastName());
       userInDb.setEmail(userRequest.getEmail());
       userInDb.setPhone(userRequest.getPhone());

        if(userRequest.getAddress()!=null)
        {
            Address address = userInDb.getAddress();
            if (address == null) {
                address = new Address();
            }
            address.setStreet(userRequest.getAddress().getStreet());
            address.setCountry(userRequest.getAddress().getCountry());
            address.setState(userRequest.getAddress().getState());
            address.setCity(userRequest.getAddress().getCity());
            address.setPincode(userRequest.getAddress().getPincode());
            userInDb.setAddress(address);
        }

       User updatedUser=userRepository.save(userInDb);

        //converting model to dto
       return mapToUserResponse(updatedUser);
    }



}
