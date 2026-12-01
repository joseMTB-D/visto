package net.anime.visto.Repositories;

import net.anime.visto.Models.Service.Auth.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UserRepository extends JpaRepository<User, String> {


}
