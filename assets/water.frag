#extension GL_OES_EGL_image_external : require
precision highp float;
varying vec2 uv;
uniform samplerExternalOES clip;
uniform mat4 videoMatrix;
uniform float water, brightness, zoom, color, time;

uniform sampler2D ripples;
float noise(vec2 p){
    return texture2D(ripples,p/256.).r-.5;
}

vec3 fireworks(vec2 point){
    vec2 lens = (point-.5)/zoom+.5;
    vec2 x = (videoMatrix*vec4(lens,0.,1.)).xy;
    return texture2D(clip,x).rgb;
}

void main(){
    float horizon = water > 2.5 ? 0. : .236;
    float d = horizon - uv.y;
    vec2 p = vec2(.5+(uv.x-.5)*1.05,.5 + (uv.y-(1.+horizon)*.5)*(1.+.82*horizon));
    vec3 col;
    if(d > 0.){
        float waves = water < .5 ? 1. : water < 1.5 ? .43 : 1.55;
        // Perspective compresses the ripples as they approach the far shore.
        vec2 q = vec2(uv.x*5.,23.*d)/(d+.092);
        float n = noise(q+vec2(.4,-.86)*time);
        float m = noise(q*2.8+vec2(-.68,1.4)*time);
        float r = noise(q*vec2(4.,7.)+vec2(.38,-1.9)*time);
        float slope = waves*(n+.56*m+.31*r);
        p.x += slope*(.016+d*.17);
        p.y = clamp(.18+d*1.52+slope*(.21+d),.04,.97);
        vec3 mirror = fireworks(p);
        col = mirror*(.8+.67*r)*exp(-d*3.5);
        col += vec3(.012,.025,.055)*(.95+.86*n+.52*m+.25*r);
    }else{
        col = fireworks(p);
        col += vec3(.01,.017,.046)+vec3(.033,.047,.084)*exp(9.*d);
    }
    if(horizon>0. && abs(d)<.008){
        float coast = noise(vec2(floor(uv.x*615.),17.)+.5)+.5;
        col += vec3(.73,.45,.24)*max(0.,coast-.84)*3.*exp(-abs(d)*760.);
    }
    if(color>.5){
        float strength=dot(col,vec3(.33,.46,.21));
        vec3 tint=color<1.5?vec3(1.62,.98,.39):vec3(.46,.95,1.64);
        col=mix(col,tint*strength,.86*smoothstep(.025,.18,strength));
    }
    gl_FragColor=vec4((1.-exp(-col*1.68))*1.12*brightness,1.);
}
