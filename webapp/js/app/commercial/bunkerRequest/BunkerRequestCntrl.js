'use strict';
app.controller('BunkerRequestCntrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, 
        $modal, utilsService, $window,$state,sharedProperties,$timeout) {

    $scope.pageCounters = [14, 16, 17, 18, 150, 500, 1000 ];

    $scope.offsetCount = 0;
    $scope.limitCount = 1000;

    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    
    $scope.emptyObject={};
    

    $scope.bunkerRequestData={
            requisitionDate:'',  requestNo:'', vessel:'',
            voyage:'',
            requiredDate:'',
            portofSupply:'',
           currentVesselPosition:'',
            remarks:'',
            vesselType:'',
            requiredDateTo:'',
            portofSupply1:'',
            noofSailingDaysPriorSupply:'',
            bunkerQuo:'',
            bunkerApp:'',
            fromDate :'',
            toDate :'',
            credittables: []    
    }
   
    
    $scope.add  = function(){
        $state.go('app.commercial.bunkerRequest.list-add');
    };
    
    $scope.getList = function() {
        var url = 'bunkerRequest/list?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
       
        $http.get(url).success(function(data) {
           if (data.success == true && !utilsService.isUndefinedOrNull(data.lBunkerRequest)) {

               for(var i =0;i<data.lBunkerRequest.length;i++){
                  var dateSplitted = data.lBunkerRequest[i].requestDate.split("/").reverse().join("/");
                  var  ms = Date.parse(dateSplitted);
                  data.lBunkerRequest[i].requestDateforSorting=ms;
               }
                $scope.rowCollection = $scope.rowCollection.concat(data.lBunkerRequest);
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        $scope.offsetCount = $scope.offsetCount + $scope.limitCount;
    };

    $scope.getList();
    
    
    // Redirecting Page For Edit  Functionality

    $scope.editBunker = function(requestNo,bunkerApp) {
        alert(requestNo+"::::::::::"+bunkerApp);
        if(bunkerApp=="Approve"){
            logger.logSuccess(("it's already Approved"));
        }
        else{
           $location.path("/bunkerRequest/edit/edit/"+requestNo);
        }

    }
    
    $scope.deleteRow = function(bunkerId) {
        ngDialog.openConfirm().then(function() {
            var url = 'bunkerRequest/delete?bunkerId=' + bunkerId;
            $http.get(url).success(function(result){
                if (result ==  true) {
                    logger.logSuccess("Deleted successfully");
                    $state.reload();
               } else {
                    logger.logError("Not Deleted ");
                }
            }).error(function(result) {
                logger.logError("Error Please Try Again");
            });
        })
    }
    
    $scope.approveBunkerConfirm = function(bunkerId, index) {
        ngDialog.openConfirm({
            template: `
                <div class="modal-header"> <h4 class="modal-title">Confirm Approval</h4> </div>
                <div class="modal-body">
                    <p>Are you sure you want to approve Bunker Request <b>` + bunkerId + `</b>?</p>
                </div>
                <div class="modal-footer">
                    <button class="btn btn-success" ng-click="confirm(true)">Yes, Approve</button>
                    <button class="btn btn-danger" ng-click="closeThisDialog()">Cancel</button>
                </div>`,
            plain: true
        }).then(function() {
            // If user clicks 'Yes', call the existing approval function
            $scope.approveBunker(bunkerId, index);
        });
    };
    
    $scope.approveBunker = function(bunkerId) {
            var url = 'bunkerRequest/approveBunker?bunkerId=' + bunkerId;
            $http.get(url).success(function(result){
                if (result ==  true) {
                    logger.logSuccess("Approved successfully");
                    $state.reload();
               } else {
                    logger.logError("Not Approved ");
                }
            }).error(function(result) {
                logger.logError("Error Please Try Again");
            });
    }
    
    $scope.sendEmailPopup = function(requestNo) {
        ngDialog.open({
            template: `
                <div class="modal-header"> <h4 class="modal-title">Send Price Enquiry</h4> </div>
                <div class="modal-body">
                    <div class="form-group">
                        <label class="control-label">To Email (Comma separated):</label>
                        <textarea class="form-control" ng-model="emailData.toEmail" rows="3" 
                            placeholder="e.g. vendor1@mail.com, vendor2@mail.com"></textarea>
                        <span class="text-danger" ng-if="emailError" style="font-size:12px;">
                            Please enter valid comma-separated email addresses.
                        </span>
                    </div>
                </div>
                <div class="modal-footer">
                    <button class="btn btn-info" ng-click="confirmSend()">Send Email</button>
                    <button class="btn btn-danger" ng-click="closeThisDialog()">Cancel</button>
                </div>`,
            plain: true,
            scope: $scope,
            controller: ['$scope', function($scope) {
                $scope.emailData = { toEmail: '', requestNo: requestNo };
                $scope.emailError = false;

                $scope.confirmSend = function() {
                    // Regex to validate multiple emails separated by commas
                    var emailReg = /^(([a-zA-Z0-9_\-\.]+)@([a-zA-Z0-9_\-\.]+)\.([a-zA-Z]{2,5}){1,25})+([, ]+(([a-zA-Z0-9_\-\.]+)@([a-zA-Z0-9_\-\.]+)\.([a-zA-Z]{2,5}){1,25})+)*$/;
                    
                    if ($scope.emailData.toEmail && emailReg.test($scope.emailData.toEmail.trim())) {
                        $scope.emailError = false;
                        $http.post('bunkerRequest/sendPriceEnquiry', $scope.emailData).success(function(data) {
                            if (data == true) {
                                logger.logSuccess("Price Enquiry Email sent successfully!");
                                $scope.closeThisDialog();
                            }
                        });
                    } else {
                        $scope.emailError = true;
                    }
                };
            }]
        });
    };    
    
    $scope.arrReq=function(requestNo) { 
       $state.go('app.operations.bunkerRequestApproval.list-confirm',{requestNo:requestNo})
    }
        
           
    /**
     * Un Lock functionality *********************
     */
    
    $scope.unLock=function(requestNo){
        ngDialog.openConfirm({template:'modalDialogId3'}).then(function() {
        var myURL = 'bunkerRequest/unlock';
        $http({
            url : myURL,
            data : requestNo,
            method : 'post',
            dataType : 'json',
            headers : {
                'Accept' : 'application/json',
                'Content-Type' : 'application/json'
            }}).success(function(result) {
                if(result==true){
                    $state.reload('app.commercial.bunkerRequest');
                    logger.logSuccess("Sucessfuly Unlocked!");
                }
            })
        })
    }
                
    $scope.editBunker = function(requestNo,status) {
       if(status=="Approve"){
           ngDialog.openConfirm({template:'modalDialogId4'}).then(function() {
           })
       }
       else{
           $state.go('app.commercial.bunkerRequest.list-edit',{requestNo:requestNo})
       }
    };
    
    $scope.view = function(requestNo) {
        $state.go('app.commercial.bunkerRequest.view',{requestNo:requestNo});
    };
    
    $('#fromDate').datetimepicker({
        format : 'DD/MM/YYYY',
       
    })
    
     $('#toDate').datetimepicker({
        format : 'DD/MM/YYYY',
       
    })
    

        $scope.Export = function(bunkerRequestData) {
        debugger;
        $scope.bunkerRequestData.fromDate = $('#fmDate').val();
        $scope.bunkerRequestData.toDate = $('#tDate').val();
/*
        if ($scope.bunkerRequestData.fromDate == "") {
            logger.logError("Select From Date");             
        }
        else if ($scope.bunkerRequestData.toDate == "") {
            logger.logError("Select To Date");
             
        }
        else if($scope.bunkerRequestData.fromDate > $scope.bunkerRequestData.toDate ){
            logger.logError("From Date Should be Less than To Date");
            
        }else{*/
            console.log(bunkerRequestData);
            $http.post('bunkerRequest/generateExcelReport', $scope.bunkerRequestData).success(function(data) {
                console.log(data);
                if (data.success == true) {
                    logger.logSuccess("Report Exported successfully!");
                    $scope.bunkerRequestData.filePath="filePath/"+data.fileName;
                    $scope.bunkerRequestData.fileName=data.fileName;
                    $timeout(function(){ $('#tbExcelExport').simulateClick('click')},100);
                     
                }
           }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
       // }
       
    }

    $.fn.simulateClick = function() {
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
    
    $scope.viewArrangedList = function(){
        $state.go('app.commercial.bunkerRequest.confirm');
        
    }

    
});


app.controller('BunkerRequestConfirmCntrl', function($scope, $rootScope, $http, $location, logger, 
        $log, ngDialog, $modal, utilsService, $window, $state, sharedProperties) {
    
    debugger;
    
    $scope.cancelConfirm = function(){
        $state.go("app.commercial.bunkerRequest.list");
        
    }
    
    
    

    $scope.pageCounters = [14, 16, 17, 18, 150, 500, 1000 ];

    $scope.offsetCount = 0;
    $scope.limitCount = 1000;

    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    
    $scope.emptyObject={};
    

    $scope.bunkerRequestData={
            requisitionDate:'',  requestNo:'', vessel:'',
            voyage:'',
            requiredDate:'',
            portofSupply:'',
            currentVesselPosition:'',
            remarks:'',
            vesselType:'',
            requiredDateTo:'',
            portofSupply1:'',
            noofSailingDaysPriorSupply:'',
            bunkerQuo:'',
            bunkerApp:'',
            fromDate :'',
            toDate :'',
            credittables: []    
    }
   
     
    $scope.getList = function() {
        var url = 'bunkerRequest/confirmList?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
       
        $http.get(url).success(function(data) {
           if (data.success == true && !utilsService.isUndefinedOrNull(data.lBunkerRequest)) {
                $scope.rowCollection = $scope.rowCollection.concat(data.lBunkerRequest);
                console.log("**** :"+data)
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        $scope.offsetCount = $scope.offsetCount + $scope.limitCount;
    };

    $scope.getList();
    
    
    // Redirecting Page For Edit  Functionality

    $scope.editBunker = function(requestNo,bunkerApp) {
        alert(requestNo+"::::::::::"+bunkerApp);
        if(bunkerApp=="Approve"){
            logger.logSuccess(("it's already Approved"));
        }
        else{
           $location.path("/bunkerRequest/edit/edit/"+requestNo);
        }

    }
    
    $scope.deleteRow = function(bunkerId) {
        ngDialog.openConfirm().then(function() {
            var url = 'bunkerRequest/delete?bunkerId=' + bunkerId;
            $http.get(url).success(function(result){
                if (result ==  true) {
                    logger.logSuccess("Deleted SuccesFully");
                    $state.reload();
               } else {
                    logger.logError("Not Deleted ");
                }
            }).error(function(result) {
                logger.logError("Error Please Try Again");
            });
        })
    }
    
 
    
    $scope.arrReq=function(requestNo) { 
       $state.go('app.operations.bunkerRequestApproval.list-confirm',{requestNo:requestNo})
    }
        
           
    /**
     * Un Lock functionality *********************
     */
    
    $scope.unLock=function(requestNo){
        ngDialog.openConfirm({template:'modalDialogId3'}).then(function() {
        var myURL = 'bunkerRequest/unlock';
        $http({
            url : myURL,
            data : requestNo,
            method : 'post',
            dataType : 'json',
            headers : {
                'Accept' : 'application/json',
                'Content-Type' : 'application/json'
            }}).success(function(result) {
                if(result==true){
                    $state.reload('app.commercial.bunkerRequest');
                    logger.logSuccess("Sucessfuly Unlocked!");
                }
            })
        })
    }
                
    $scope.editBunker = function(requestNo,status) {
       if(status=="Approve"){
           ngDialog.openConfirm({template:'modalDialogId4'}).then(function() {
           })
       }
       else{
           $state.go('app.commercial.bunkerRequest.list-edit',{requestNo:requestNo})
       }
    };
    
    $scope.view = function(requestNo) {
        $state.go('app.commercial.bunkerRequest.view',{requestNo:requestNo});
    };
    
    
    
    
});

