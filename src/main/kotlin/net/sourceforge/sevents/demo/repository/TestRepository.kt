package net.sourceforge.sevents.demo.repository

import net.sourceforge.sevents.demo.entity.TestEntity
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface TestRepository: JpaRepository<TestEntity, Long> {
}