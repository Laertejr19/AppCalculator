package com.example.appcalculator;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;
import java.util.List;

public class PessoaDAO {
    private Conexao conexao;
    private SQLiteDatabase banco;

    public PessoaDAO(Context context) {
        conexao = new Conexao(context);
        banco = conexao.getWritableDatabase();
    }

    public long inserir(Pessoa pessoa) {
        ContentValues values = new ContentValues();
        values.put("id", pessoa.getId());
        values.put("nome", pessoa.getNome());
        values.put("email", pessoa.getEmail());
        values.put("senha_hash", pessoa.getSenhaHash());
        return banco.insert("pessoa", null, values);
    }

    public Pessoa obterPorEmail(String email) {
        Cursor cursor = banco.query("pessoa", new String[]{"id", "nome", "email", "senha_hash"},
                "email = ?", new String[]{email}, null, null, null);
        if (cursor != null && cursor.moveToFirst()) {
            Pessoa p = new Pessoa();
            p.setId(cursor.getString(0));
            p.setNome(cursor.getString(1));
            p.setEmail(cursor.getString(2));
            p.setSenhaHash(cursor.getString(3));
            cursor.close();
            return p;
        }
        if (cursor != null) cursor.close();
        return null;
    }

    public List<Pessoa> obterTodos() {
        List<Pessoa> pessoas = new ArrayList<>();
        Cursor cursor = banco.query("pessoa", new String[]{"id", "nome", "email", "senha_hash"},
                null, null, null, null, null);
        while (cursor.moveToNext()) {
            Pessoa p = new Pessoa();
            p.setId(cursor.getString(0));
            p.setNome(cursor.getString(1));
            p.setEmail(cursor.getString(2));
            p.setSenhaHash(cursor.getString(3));
            pessoas.add(p);
        }
        cursor.close();
        return pessoas;
    }
}