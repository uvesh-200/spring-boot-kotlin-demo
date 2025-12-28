package com.example.demo.service

import com.example.demo.entity.User
import com.example.demo.repository.UserRepository
import org.springframework.stereotype.Service

@Service
class UserService(private val userRepository: UserRepository) {

    fun createUser(user: User): User {
        return  userRepository.save((user))
    }

    fun findAllUsers(): List<User> {
        return userRepository.findAll()
    }

    fun findUserById(id: Long): User {
        return userRepository.findById(id)
            .orElseThrow { RuntimeException("User not found with id $id") }
    }

    fun updateUser(updatedUser: User, id: Long): User {
       val user = findUserById(id)
        user.name = updatedUser.name
        user.email = updatedUser.email
        return userRepository.save(user)
    }

    fun deleteUserById(id: Long) {
        return userRepository.deleteById(id)
    }
}