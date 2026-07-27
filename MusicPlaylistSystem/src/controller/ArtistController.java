/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controller;

import model.Artist;
import service.ArtistService;

public class ArtistController {

    private ArtistService service = new ArtistService();

    public void addArtist(int id,String name){

        service.addArtist(id,name);

    }

    public void viewArtists(){

        for(Artist artist : service.getArtists()){

            System.out.println(artist);

        }

    }

    public void updateArtist(int id,String name){

        service.updateArtist(id,name);

    }

    public void deleteArtist(int id){

        service.deleteArtist(id);

    }

}
