package com.daniel.backend.sharing;

import com.daniel.backend.auth.Users;
import com.daniel.backend.file.Files;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FilePermissionRepo extends JpaRepository<FilePermission, Long> {

    List<FilePermission> findBySharedWithEmail(String email);

    List<FilePermission> findByFileId(Long fileId);

    List<FilePermission> findAllByFileIdAndSharedWithEmail(Long fileId, String email);

    Optional<FilePermission> findByFileAndSharedWith(Files file, Users receiver);
}
