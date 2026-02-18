package net.sourceforge.sevents.demo.entity

import jakarta.persistence.*

@Entity
@Table(name = "test")
class TestEntity (
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false)
    var id: Long? = null,

    var key: String? = null,

    var value: String? = null,
)
