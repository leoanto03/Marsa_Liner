   app.directive('smartCkEditor', function () {

       var linkFunction = function(scope, element, attrs) {
           var keys = Object.keys(CKEDITOR.instances);
           if(keys.length > 0){
               for(var key in keys){
                   CKEDITOR.remove(CKEDITOR.instances[keys[key]]);
               }
           }
               CKEDITOR.replace( 'editor1', { height: '380px', startupFocus : false} );
       };
       var ckEditorHtml = '<textarea '
           +'class="form-control input-sm" name="editor1"></textarea>'
       return {
           restrict : 'E',
           transclude: 'true',
           scope : {
               ngModel : '=ngModel',
           },
           template : ckEditorHtml,
           link : linkFunction,
       };

   });
