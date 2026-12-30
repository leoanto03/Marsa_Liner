'use strict';
app.controller('bookinglistCtrl', function($scope,$filter, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, $window,toaster) {
    $scope.hideUploadIcon=false;
    //$scope.showEmptyLabel = false;
    $scope.offsetCount = 0;
    $scope.limitCount = 100;
    $scope.rowCollection = [];
    $scope.itemsByPage = 150;

    // Get Booking Request List
    $scope.getList = function() {
        var url = 'booking/request/list?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount + '&formCode='+$('#form_code_id').val();
        $http.get(url).success(function(data) {
console.log("My data");
console.log(data);
            if (data.success == true && !utilsService.isUndefinedOrNull(data.lBookingRequest)) {
                $scope.rowCollection = $scope.rowCollection.concat(data.lBookingRequest);
            }
            $scope.showEmptyLabel = $scope.rowCollection.length == 0 ? true : false;
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        $scope.offsetCount = $scope.limitCount + $scope.offsetCount;
    };

    $scope.getList();
    
    
    //working
/*    $scope.deleteAllBooking = function(displayedCollection, index) {
        console.log( displayedCollection)
   
        $scope.bookingList    = displayedCollection
        var deleteList = $filter('filter')( $scope.bookingList   , { isSelect: true}, true) 
           $scope.finalList = [];
        for ( var objVoyage in  deleteList) {
               var stack = deleteList[objVoyage].stackCode;
               if(stack  != 'VERESK')
                   {
                   $scope.finalList.push
                   var rowNum = "Row " + (Number(objVoyage) + 1) + " :";
                   logger.logError("Please select veresk stack only  for record "+ rowNum);
                   
                   }
               else
                   {
                  var objWholeData = {
                           'deleteList' : deleteList,
      
                       };

                           var myURL = 'booking/request/email';
                           $http({
                               url : myURL,
                               data : objWholeData,
                               method : 'post',
                               dataType : 'json',
                               headers : {
                                   'Accept' : 'application/json',
                                   'Content-Type' : 'application/json'
                               }
                           }).success(function(data) {
                               console.log("email result")
                           if(data.success == true)
                               {
                               logger.logSuccess("Mail sent successfully");    
                               }

                      
        });

                   };
           }
    }*/
    $scope.deleteveresk = function(displayedCollection, index) {
        console.log( displayedCollection)
        $scope.bookingList    = displayedCollection
        $scope.finalList = [];
        debugger;
        var deleteList = $filter('filter')( $scope.bookingList   , { isSelect: true}, true) 
              angular.forEach(deleteList, function(value, key) {
                  if(value.stackCode == 'VERESK')
                      {
                $scope.finalList.push(value);
                console.log("final lsit")
                console.log( $scope.finalList)
                      }
                  else
                      {
                      var rowNum = "Row " + (Number(key) + 1) + " :";        
                      logger.logError(rowNum +"is not a veresk entry");
                      }
              });

        if($scope.finalList.length > 0)
               var objWholeData = {
                    'deleteList' : $scope.finalList,

                };

                   var myURL = 'booking/request/email';
                    $http({
                        url : myURL,
                        data : objWholeData,
                        method : 'post',
                        dataType : 'json',
                        headers : {
                            'Accept' : 'application/json',
                            'Content-Type' : 'application/json'
                        }
                    }).success(function(data) {
                        console.log("email result")
                    if(data.success == true)
                        {
                        logger.logSuccess("Mail sent successfully");    
                        }

               

            });
     
                   };
        
    

    // Delete Booking Request
    $scope.deleteRow = function(bookingReqNo,bookingDetailId, index) {
        var BookingRequestResultBean = {
                "bookingDetailId" :bookingDetailId,
                "bookingReqId" :    bookingReqNo
        }
        ngDialog.openConfirm().then(function() {
            var myURL = 'booking/request/deleteBookingRequest';
            $http({
                url : myURL,
                data : BookingRequestResultBean,
                method : 'post',
                dataType : 'json',
                headers : {
                    'Accept' : 'application/json',
                    'Content-Type' : 'application/json'
                }
            }).success(function(data) {
                if (data == true) {
                    var tableData = $scope.rowCollection;
                    $scope.rowCollection.splice(index, 1);
                    logger.logSuccess("BookingRequest Deleted Successfully");
                } else
                    logger.logError("Error in Delete BookingRequest!");
            }).error(function(data) {
                logger.logError("Error in Delete BookingRequest!");
            });

        }, function(reason) {
            console.log('Modal promise rejected. Reason: ', reason);
        });

    };

    // navigate to add page
    $scope.add = function() {
        $location.path('booking/bookingrequest/add');
    };

    // navigate to edit page
    $scope.editbookingRequest = function(bookingReqId) {
        $location.path('booking/bookingrequest/edit/' + bookingReqId);

    };

    // navigate to view page
    $scope.viewBookingRequest = function(bookingReqId) {
        $location.path('booking/bookingrequest/view/' + bookingReqId);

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
        $scope.hideUploadIcon = true;
    };

    $rootScope.uploadFile = function(element) {

        console.log("excel file");
        $scope.excelfile = element.files[0];
        console.log($scope.excelfile);
    }

    $rootScope.closeFileDialog = function() {
		ngDialog.close();
		$scope.hideUploadIcon = false;
    };

    $rootScope.uploadBookingRequest = function(actionFlag) {
        
        console.log("upload file");
        if($scope.excelfile != undefined && $scope.excelfile.size > 0){
            $('.LoadingIndicator').show();
            ngDialog.close();
        var excelfile = $scope.excelfile;
        var fileExtension = excelfile.name;
        var fName = [];
        fName = fileExtension.split(".");
       // for (var i = 0; i < fName.length; i++) {
            if (fName[fName.length - 1] == "XLS" || fName[fName.length - 1] == "xls") {
                var frmData = new FormData();
                frmData.append("file", excelfile);
                frmData.append("actionFlag",actionFlag);
                $.ajax({
                    type : "POST",
                    url : "booking/request/uploadfile",
                    data : frmData,
                    contentType : false,
                    processData : false,
                    success : function(result) {
                        console.log("result")
                        console.log(result)
                        if (result.success) {
                            if(result.message!=undefined && result.message!='' && result.message.includes('credit customer')){
                                toaster.pop('error', "Please check errors" ,result.message, 50000, 'trustedHtml');
                                ngDialog.openConfirm({
                                    template :

                                    ' <div class="modal-header">ERROR</div> ' + '  <div class="row"> ' + '  <div class="col-lg-12"> ' + '   <div class="col-lg-12"> ' +result.message+ '  <div class="modal-footer">' +

                                    '    <button class="btn btn-danger" ng-click="closeThisDialog()">Close</button>' + '  </div>',                  
                                    plain : true,
                                    scope : $scope
                                })
                                $('.LoadingIndicator').hide();
                                $scope.hideUploadIcon = false;
                            }else{
                                $scope.errorData =  result.message;
                                logger.logSuccess("File Uploaded Successfully");
                                    ngDialog.open({
                                        template : 'uploadAlertModal',
                                        scope : $scope,
                                        showClose: false
                                    });        
                                     $('.LoadingIndicator').hide();
                                     $scope.hideUploadIcon = false;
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
                             $('.LoadingIndicator').hide();
                             $scope.hideUploadIcon = false;
                        }

                    }

                });
            } else {
          logger.logError('Please upload file in .xls format')
          $scope.hideUploadIcon = false;
}

       // }
      
      }else{
          logger.logError('Please choose a file !');
      }
    }
          
    
    $scope.closeErrorDialog = function() {
        ngDialog.close();
    }
    
$scope.deleteAllBooking =function(){
        $location.path('booking/bookingrequest/delete');
    }

});
