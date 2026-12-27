/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Record.java to edit this template
 */
package id.ac.uniska.pbo2.arenabook.model;

import java.time.LocalDateTime;

public record Pengguna(int id, String username, String passwordHash, Peran peran,
        int percobaanGagal, LocalDateTime terkunciSampai) {}