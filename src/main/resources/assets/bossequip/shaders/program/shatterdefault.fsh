#version 150

uniform sampler2D DiffuseSampler;

in vec2 texCoord;

out vec4 fragColor;

void main() {
    vec4 diffuseColor = texture(DiffuseSampler, texCoord);
    fragColor = mix(vec4(diffuseColor.r + 0.03, 0.023, 0.023, diffuseColor.a), vec4(0, 0, 0, 1),  distance(texCoord, vec2(0.5, 0.5)));
}