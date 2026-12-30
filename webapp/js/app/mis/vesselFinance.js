'use strict';
app.controller('vslFinListCtrl', function($scope,$filter, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, $window,toaster) {
    $scope.hideUploadIcon=false;
    //$scope.showEmptyLabel = false;
    $scope.offsetCount = 0;
    $scope.limitCount = 100;
    $scope.rowCollection = [];
    $scope.itemsByPage = 150;
    $scope.hideAddIcon = true;
    $scope.vslFin = {
            vesselName : '',
            yearOfBuild : '',
            rfCapacity : ''
    }
    // Get List
    $scope.getList = function() {
        $http.post('app/vslFinDet/list', $scope.vslFin).success(function(data) {
            if (data.success == true && !utilsService.isUndefinedOrNull(data.hdrList)) {
                $scope.rowCollection = $scope.rowCollection.concat(data.hdrList);
            }
            $scope.showEmptyLabel = $scope.rowCollection.length == 0 ? true : false;
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        $scope.offsetCount = $scope.limitCount + $scope.offsetCount;
    };

    $scope.getList();
    

    // Delete Booking Request
    $scope.deleteRow = function(uId,index ) {
        ngDialog.openConfirm().then(function() {
            $http.get('app/vslFinDet/delete?uId='+uId).success(function(data) {
                if (data.success == true) {
                    $scope.displayedCollection.splice(index, 1);
                    logger.logSuccess("Deleted successfully");
                } else {
                    logger.logError("Unable to delete!");
                }
            }).error(function(data) {
                logger.logError("Please try again later.");
            });
        }, function(reason) {
            console.log('Modal promise rejected. Reason: ', reason);
        });
    }

    // navigate to view page
    $scope.viewBookingRequest = function(bookingReqId) {
        $location.path('app/vslFinDet/view/' + bookingReqId);

    }

    // excel

    // $scope.hideAddIcon=true;
    // $scope.hideEditIcon=true;

    $scope.fileUpload = function() {
        ngDialog.close();
        ngDialog.open({
            template : 'fileModal',
            scope : $scope
        });
    };

    $rootScope.uploadFile = function(element) {

        console.log("excel file");
        $scope.excelfile = element.files[0];
        console.log($scope.excelfile);
    }

    $rootScope.closeFileDialog = function() {
        ngDialog.close();
    };

    $rootScope.uploadVslDtl = function(actionFlag) {
        
        console.log("upload file");
        if($scope.excelfile != undefined && $scope.excelfile.size > 0){
            ngDialog.close();
        var excelfile = $scope.excelfile;
        var fileExtension = excelfile.name;
        var fName = [];
        fName = fileExtension.split(".");
        for (var i = 0; i < fName.length; i++) {
            if (fName[i] == "XLS" || fName[i] == "xls" || fName[i] == "XLSX" || fName[i] == "xlsx") {
                var frmData = new FormData();
                frmData.append("file", excelfile);
                frmData.append("actionFlag",actionFlag);
                $.ajax({
                    type : "POST",
                    url : "app/vslFinDet/uploadfile",
                    data : frmData,
                    contentType : false,
                    processData : false,
                    success : function(result) {
                        console.log("result")
                        console.log(result)
                        if (result.success) {
                            if(result.message!=undefined && result.message!=''){
                                toaster.pop('error', "Please check errors" ,result.message, 50000, 'trustedHtml');
                                ngDialog.openConfirm({
                                    template :

                                    ' <div class="modal-header">ERROR</div> ' + '  <div class="row"> ' + '  <div class="col-lg-12"> ' + '   <div class="col-lg-12"> ' +result.message+ '  <div class="modal-footer">' +

                                    '    <button class="btn btn-danger" ng-click="closeThisDialog()">Close</button>' + '  </div>',                  
                                    plain : true,
                                    scope : $scope
                                })
                            }else{
                                logger.logSuccess("File Uploaded Successfully");
                                    ngDialog.open({
                                        template : 'uploadAlertModal',
                                        scope : $scope,
                                        showClose: false
                                    });        
                                }
                            
                        } else {
//                            logger.logError(result.message);
                            toaster.pop('error', "Please check errors" ,result.message, 50000, 'trustedHtml');
                            $scope.uploadFailAlertModalMsg =result.message; 
                            ngDialog.open({
                                template : 'uploadFailAlertModal',
                                scope : $scope,
                                showClose: false
                            });
                        }

                    }

                });
            }

        }
      }else{
          logger.logError('Please choose a file !')
      }
    }
          
    
    $scope.closeErrorDialog = function() {
        ngDialog.close();
    }
    
    $scope.cancel =function(){
        $location.path('/mis/vesselFinDetail/list');
    }
    
    $scope.view = function(uId,index ){
        $location.url('/mis/vesselFinDetail/view?uId='+uId);
    }

});

app.controller('vslFinViewCtrl', function($scope,$filter, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, $window,toaster) {
    var uId = $location.search().uId;
    
    $http.post('app/vslFinDet/edit',uId).success(function(resultBean) {
        if (resultBean.success == true) {
            $scope.annDtls=resultBean.annualDtl;
            $scope.vslFin=resultBean.hdrBean;
        } else {
            logger.logError("Please try again later!");
        }
    }).error(function(data) {
        logger.logError("Unable To Fetch!");
    });
    
    $scope.cancel =function(){
        $location.path('/mis/vesselFinDetail/list');
    }
})


