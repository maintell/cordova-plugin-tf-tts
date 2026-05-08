var exec = require('cordova/exec');

module.exports = {
    init: function(success, error) {
        exec(success, error, 'ChineseTTS', 'init', []);
    },

    speak: function(text, success, error) {
        exec(success, error, 'ChineseTTS', 'speak', [text]);
    },

    stop: function(success, error) {
        exec(success, error, 'ChineseTTS', 'stop', []);
    }
};