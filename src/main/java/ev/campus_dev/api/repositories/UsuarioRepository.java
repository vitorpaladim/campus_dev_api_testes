package ev.campus_dev.api.repositories;

import ev.campus_dev.api.models.usuario.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;


// TESTE PARA MELHORAR REPOSITORY


@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> { // Mantive o ID como Long

    /**
     * Busca um usuário pelo email (antes era emailUniversitario)
     */
    Optional<Usuario> findByEmail(String email); // Ajustei para "findByEmail"

    /**
     * Verifica se existe um usuário com o email informado
     */
    boolean existsByEmail(String email); // Ajustei para "existsByEmail"

    /**
     * Busca usuários por nome completo (busca parcial, case insensitive)
     */
    @Query("SELECT u FROM usuario u WHERE LOWER(u.nomeCompleto) LIKE LOWER(CONCAT('%', :nome, '%'))")
    Optional<Usuario> findByNomeCompletoContainingIgnoreCase(@Param("nome") String nome);

    /**
     * Busca usuários por curso (case insensitive)
     */
    @Query("SELECT u FROM usuario u WHERE LOWER(u.curso) = LOWER(:curso)")
    Optional<Usuario> findByCursoIgnoreCase(@Param("curso") String curso);

    /**
     * Busca usuários por semestre
     */
    Optional<Usuario> findBySemestre(String semestre); // Ajustei para String para bater com seu modelo Desenvolvedor

    /**
     * Busca usuários que possuem uma determinada skill
     */
    @Query("SELECT u FROM usuario u WHERE LOWER(u.skills) LIKE LOWER(CONCAT('%', :skill, '%'))")
    Optional<Usuario> findBySkillsContainingIgnoreCase(@Param("skill") String skill);
}