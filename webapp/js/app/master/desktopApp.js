'use strict';
app.controller('desktopAppCtrl', function($scope, $rootScope, $http, logger, $timeout, $log, ngDialog, $modal, $location,$state, $filter, utilsService) {
    $scope.hideBreadcrumb=true;
    $scope.hideEditIcon=true;
    $scope.customerlist = [];
    $scope.portList =[];
    
    $scope.desktopApp = {
            uploadFile : ''
    }
    
    // Document Upload
    $rootScope.uploadFile = function(element) {
        $scope.appfil = element.files[0];
    }
    $scope.appFileName = "";
    $scope.appFilePath = "";
    $rootScope.fileUpload = function() {
        $('#importbutton').attr('disabled',true);
        ngDialog.close();
        if($scope.excelfile!=undefined && $scope.excelfile!='' ){
        var excelfile = $scope.excelfile;
        var fileExtension = excelfile.name;
                var frmData = new FormData();
                frmData.append("file", excelfile);
                $.ajax({
                    type : "POST",
                    url : "app/portnet/uploadfile",
                    data : frmData,
                    contentType : false,
                    processData : false,
                    success : function(result) {
                        if (result.success) {
                            logger.logSuccess(result.message);
                            $state.reload();
                            $('#importbutton').attr('disabled',false);
                        } else {
                            logger.logError(result.message);
                            $('#importbutton').attr('disabled',false);
                        }
                      
                    }

                });

        }
        else{
            logger.logError("Please select file");
            $('#importbutton').attr('disabled',false);
        }
    };
    
    // Download
    $scope.fileDownload = function() {
        $("#fileExport").bind('click', function() {
        });
        $("#fileExport").simulateClick1('click');

    }
    $.fn.simulateClick1 = function() {
        return this.each(function() {
            if ('createEvent' in document) {
                var doc = this.ownerDocument, evt = doc.createEvent('MouseEvents');
                evt.initMouseEvent('click', true, true, doc.defaultView, 1, 0, 0, 0, 0, false, false, false, false, 0, null);
                this.dispatchEvent(evt);
            } else {
                this.click(); // IE
            }
        });
    }

    
});