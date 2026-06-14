/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package logic;

/**
 *
 * @author PC
 */

import java.io.Serializable;

public class CompatibilityResult implements Serializable{
    public static final long serialVersionUID = 1L;
    
    public final boolean bloodCompatible;
    public final boolean infectionCompatible;
    public final double score;
    public final String result;

    public CompatibilityResult(boolean bloodCompatible, boolean infectionCompatible,
                               double score, String result) {
        this.bloodCompatible     = bloodCompatible;
        this.infectionCompatible = infectionCompatible;
        this.score               = score;
        this.result              = result;
    }
    
    
}


