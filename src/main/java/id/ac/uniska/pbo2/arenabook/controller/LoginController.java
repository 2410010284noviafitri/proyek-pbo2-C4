/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.arenabook.controller;

import id.ac.uniska.pbo2.arenabook.dao.DataAksesException;
import id.ac.uniska.pbo2.arenabook.model.Pengguna;
import id.ac.uniska.pbo2.arenabook.service.AuthService;
import id.ac.uniska.pbo2.arenabook.service.LoginException;
import id.ac.uniska.pbo2.arenabook.view.FormLogin;
import java.util.Arrays;
import java.util.function.Consumer;

public class LoginController {
    public LoginController(AuthService auth, FormLogin view, Consumer<Pengguna> saatBerhasil) {
        view.getMasukButton().addActionListener(e -> {
            char[] sandi = view.getSandi();
            try {
                Pengguna pengguna = auth.login(view.getUsername(), sandi);
                view.dispose();
                saatBerhasil.accept(pengguna);
            } catch (LoginException | DataAksesException ex) {
                view.gagal(ex.getMessage());
            } finally {
                Arrays.fill(sandi, '\0');
            }
        });
    }
}