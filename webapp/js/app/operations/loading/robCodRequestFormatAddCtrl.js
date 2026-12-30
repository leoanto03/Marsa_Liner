'use strict';
app.controller('robCodRequestFormataddCtrl', function($scope, $rootScope, $injector,$filter, $http, $location, logger, utilsService, $state, sharedProperties, $window,$stateParams,toaster,validationService) {

   
    $scope.rob = {
            robNo : '',
            vessel : '',
            unit20 : '',        
            unit40 : '',
            container:'',
            charge:'',
            robReason:'',
            robCost:'',
            trade:'',
            comments:'',
            customer:'',
            isEdit:false,
            files:[],
            fromPort:'',
            toPort :'',
            emptyLaden:'',
            vesselName:'',
            vesselId :'',
            voyageNo : '',
            codFee : '',
            sailingDate :'',
            payer :'',
            slot: '',
            payer1:'',
            vslOptr : '',
            wbNo : ''
    };
 
    
    $scope.customerList=[];
    $scope.portList =[];
    $scope.test=function(){
        $http.get('app/robcod/getdropList').success(function(datas) {
            console.log(datas);
            $scope.customerList = datas.selectivitybean;
            $scope.portList = datas.portbean;
            $scope.payerList = datas.payerbean;
            $scope.slotList = datas.slotbean;
            
        }).error(function(data) {

        });
        
        $http.get('app/freightmanifest/vessel').success(function(datas) {
            console.log("vessel");
            console.log(datas);
            $scope.vesselList = datas;
        }).error(function(data) {
        });
     
    }
    $scope.test();
    
    $scope.$watch('trnewObj', function(newValue, oldValue) {
        $scope.rob.vslOptr=newValue.cvslOptr;
//        $scope.voyageList=[];
   });
    
    $scope.$watch('rob.vesselId', function(newValue, oldValue) {
        console.log("voyage list");
        $scope.voyageList=[];
        if (newValue != '' && newValue != undefined) {
            $http.get('app/commonUtility/voyageList?vesselCode='+$scope.rob.vesselId).success(function(data) {
                console.log(data);
                $scope.voyageList = data;
            }).error(function(data) {
            });
            
            var data = $filter('filter')($scope.vesselList, {
                id : $scope.rob.vesselId
            },true)[0];
            $scope.rob.vesselName=data.text;
            
            console.log("Data");
            console.log(data);
        }
   });
    
    $scope.$watch('rob.voyageNo', function(newValue, oldValue) {
        console.log("Customer list");
        $scope.mloList=[];
        if (newValue != '' && newValue != undefined) {
            
            //$http.get('app/loadingSummary/voyagePort?voyageCode='+$scope.rob.voyageNo).success(function(datas) {
			$http.get('app/robcod/voyagePort?voyageCode='+$scope.rob.voyageNo).success(function(datas) {
                $scope.polList= datas.listPolList;
                $scope.podList= datas.listPodList;
                console.log(datas.listPolList);
                console.log(datas.listPodList);
                
                }).error(function(data) {
                });
            
            //'app/loadingSummary/voyagePort?voyageCode=' + voyageCode
        }
   });
    
    
    $scope.currentURL=$location.protocol() + '://'+ $location.host() +':'+  $location.port()+"/#" +$location.path();
    $scope.checkundefined = function(value) {
        var invalid = false;
        if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
            invalid = true;
        }
        return invalid;

    }

    $http.post('app/dashboard/getUserObj').success(function(datas) { 
        $scope.userDetails=datas;
    }).error(function(datas) {
    });
  
    $scope.isEdit=false;
    var robNo = $stateParams.robNo;
    if(robNo == undefined){
     
        $scope.rob.isEdit=false;
    }else {
    $http.post('app/robcod/edit',robNo).success(function(result) {
        if (result.isEdit == false) {
            logger.logError("Please Try Again");
        } else {
            console.log("************")
            console.log(result)
            $scope.rob=result;
            if(result.robCost == 0)
                {
                $scope.rob.robCost =0.0;
                }
            $scope.rob.isEdit=true;
        }
    }).error(function(data) {
        console.log("data" + data);
    });
    }
    
    $rootScope.uploadFile = function(element) {
        $scope.excelfile = element.files[0];
    }

    $scope.files = [];
    $scope.rob.files = [];
    $scope.downloadNewFile = function(id) {
        $("#tbnewExport" + id).bind('click', function() {
            // alert('clicked');

        });
        $("#tbnewExport" + id).simulateClick('click');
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
    $scope.adduploadfiles = function() {
        var obj = []

        if ($scope.checkundefined($scope.excelfile)) {
            logger.logError("Please select the file");
        } else {
            obj = $filter('filter')($scope.rob.files, {
                filename : $scope.excelfile.name
            }, true);
        }

        if (obj != undefined && obj.length > 0) {
            logger.logError($scope.excelfile.name + " same file already added");
        } else {
            
            if ($scope.checkundefined($scope.rob.files)) {
                $scope.rob.files = [];
            }
            if (!$scope.checkundefined($scope.excelfile)){
                $scope.files.push($scope.excelfile);
                
                $scope.rob.files.push({
                    filename : $scope.excelfile.name,
                    filepath : '',
                   robid : ''
                });
            }

        }

    }

    
   /* $rootScope.uploadFile = function(element) {
        $scope.excelfile = element.files[0];
    }
    $scope.files=[];
    $scope.adduploadfiles = function() {
        var obj = []

        if ($scope.checkundefined($scope.excelfile)) {
            logger.logError("Please select the file");
        } else {
            obj = $filter('filter')($scope.rob.files, {
                filename : $scope.excelfile.name
            }, true);
        }

        if (obj != undefined && obj.length > 0) {
            logger.logError($scope.excelfile.name + " same file already added");
        } else {
            $scope.files.push($scope.excelfile);
            $scope.rob.files.push({
                filename : $scope.excelfile.name,
                filepath : '',
                invoiceno : ''
            });

        }

    }*/
  
    $scope.deleteuploadfiles = function(filename) {
        $scope.tempfiles = [];
        $scope.tempfilename = [];
        angular.forEach($scope.files, function(row, index) {
            if (filename != row.name) {
                $scope.tempfiles.push(row);
            }

        });

        angular.forEach($scope.rob.files, function(row, index) {
            if (filename != row.filename) {
                $scope.tempfilename.push(row);
            }

        });
        $scope.files = $scope.tempfiles;
        $scope.rob.files = $scope.tempfilename;

    }
    $scope.save = function(RobCodForm,rob) {
        if($scope.files!=null && $scope.files.length>0){
            if (new validationService().checkFormValidity($scope.RobCodForm)) {
                if (rob.charge != null && rob.charge != undefined && rob.charge != '') {
                    $http.post('app/robcod/add', rob).success(function(result) {
                        console.log("result" + result);
                        if (result.success == true) {
                            logger.logSuccess("ROB Saved successfully!");
                            if ($scope.files.length > 0) {
                                
                                angular.forEach($scope.files, function(files, index) {
                                    var frmData = new FormData();
                                    frmData.append("file", files);
                                    frmData.append("robId", result.robCode);
                                    $.ajax({
                                        type : "POST",
                                        url : "app/robcod/saveuploadfile",
                                        data : frmData,
                                        contentType : false,
                                        processData : false,
                                        success : function(result) {
                                            logger.logSuccess("File Saved successfully!");
                                            $state.go('app.operations.loading.robCodRequestFormat');
                                        }
                                    });
                                });

                            }else{/*
                                logger.logError("Please Select the File and Click Plus Button");
                            */}
                            
                          
                            
                        } else {
                            if (result.message != null && result.message != '' && result.message != undefined) {
                                logger.logError(result.message);                                
                            } else {
                                logger.logError("Unable to save");
                            }
                        }
                    }).error(function(result) {
                        console.log("data" + result);
                    });
                }else{
                    logger.logError("Please mention Chargeable To!");
                }

            } else{
                toaster.pop('error', "Please fill the required fields", 
                        logger.getErrorHtmlNew($scope.RobCodForm.$validationSummary), 555000, 'trustedHtml');
                  }
        } else{
            logger.logError("Please upload documents!");
        }
    };
    
    
    $scope.cancel = function()
    {
        $location.path("/operations/loading/robCodRequestFormat");
    }
    
    $scope.reset = function()
    {
    if ($scope.rob.isEdit == false)
        {
        $scope.rob.robNo ='';
        $scope.rob.vessel  ='';
        $scope.rob.units  ='';        
        $scope.rob.twenty  ='';
        $scope.rob.container ='';
        $scope.rob.charge ='';
        $scope.rob.robReason ='';
        $scope.rob.robCost ='';
        $scope.rob.trade ='';
        $scope.rob.comments ='';
        $scope.rob.customer='';
        $scope.rob.fromPort='';
        $scope.rob.toPort='';
        $scope.rob.emptyLaden='';
        $scope.rob.woNo = ' ';
        }
    else{
        $http.post('app/robcod/edit',robNo).success(function(result) {
            if (result.isEdit == false) {
                logger.logError("Please Try Again");
            } else {
                console.log("************")
                console.log(result)
                $scope.rob=result;
                
                $scope.rob.isEdit=true;
            }
        }).error(function(data) {
            console.log("data" + data);
        });
        
    }
    }
    
    
    $scope.update = function(RobCodForm,rob) {
        if( ($scope.files!=null && $scope.files.length>0) || (rob.files!=null && rob.files.length>0 ) ){
            if (new validationService().checkFormValidity($scope.RobCodForm)) {
                if (rob.charge != null && rob.charge != undefined && rob.charge != '') {
                $http.post('app/robcod/update', rob).success(function(result) {
                    if (result.success == true) {

                        if ($scope.files.length > 0) {
                            
                            angular.forEach($scope.files, function(files, index) {
                                var frmData = new FormData();
                                frmData.append("file", files);
                                frmData.append("robId", result.robCode);
                                $.ajax({
                                    type : "POST",
                                    url : "app/robcod/saveuploadfile",
                                    data : frmData,
                                    contentType : false,
                                    processData : false,
                                    success : function(result) {
//                                        logger.logSuccess("Saved successfully!");
                                        $state.go('app.operations.loading.robCodRequestFormat');
                                    }
                                });
                            });

                        }

                    logger.logSuccess("Updated successfully!");
                        $state.go('app.operations.loading.robCodRequestFormat');
                    } else {
                        if (result.message != null && result.message != '' && result.message != undefined) {
                            logger.logError(result.message);                                
                        } else {
                            logger.logError("Not Updated!");
                        }
                    }
                }).error(function(data) {
                    console.log("data" + data);
                });
            }else{
                logger.logError("Please mention Chargeable To!");
            }
          } else{
                toaster.pop('error', "Please fill the required fields", 
                        logger.getErrorHtmlNew($scope.RobCodForm.$validationSummary), 5000, 'trustedHtml');
              }
        }else{
            logger.logError("Please upload documents!");
        }
    }
    
   /* $scope.downloadNewFile = function(id) {
        $("#tbnewExport" + id).bind('click', function() {
             alert('clicked');

        });
        $("#tbnewExport" + id).simulateClick('click');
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
    }*/
});