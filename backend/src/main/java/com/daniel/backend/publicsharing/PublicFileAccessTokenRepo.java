package com.daniel.backend.publicsharing;

import com.daniel.backend.file.Files;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PublicFileAccessTokenRepo extends JpaRepository<PublicFileAccessToken, Long> {
    Optional<PublicFileAccessToken> findByTokenAndActiveTrue(String token);

    List<PublicFileAccessToken> findAllByFileOwnerEmailAndActiveTrue(String ownerEmail);

    void deleteAllByFile(Files file);
}
