app.controller('dangerousGoodsEditCtrl', function($scope, $rootScope, $http, $location, logger, 
        $log, ngDialog, $modal, utilsService, $filter, $window, $stateParams,
        $state, sharedProperties, toaster, validationService,$controller,LoadingSummaryService) {

    $scope.sectorList = [];
    $scope.portList = [];

$scope.dg = {
    dgReqNo : '',   
    status : '',
    voyage : '',
    vessel : '',
    vesselCode : '',
    pol : '',
    pod : '',
    destination : '',
    bookingNo: '',
    outerPacking: '',
    isEdit : '',
    innerPacking  : '',
    testMarked : '',
    unNo : '',
    shippingName : '',
    dgClass : '',
    packingGroup : '',
    netWeight : '',
    flashPoint : '',
    subsidaryLevel : '',
    emsMfagNo : '',
    marinePollutant : '',
    solidLiquid : '',
    drumCapacity : '',
    emergencyContact : '',
    status : '',
    reqDate : '',
    remarks:'',
    limitedQty:'',
    exceptedQty:'',
    grossWeight:'',
    containerSeq:'',
    files:[], 
    gomaladei:'',
    technicalName:''
        
    };
     
    $scope.isEdit = false;
    $scope.isDraft = true;
    $scope.draft = true;
    $scope.requestApproval = false;
    $scope.approved = false;
    $scope.showSave = true;
    $scope.showSubmit = true;
    $scope.textSave = "Draft";
    $scope.textSubmit = "Request For Approval";

$scope.defaultvesselist = [];
    $scope.defaultvoyageList = [];
var temp=0;
var temp1=0;
var v='';
var voy='';
    $scope.getVesselList = function() {
        // Get Vessel dropDown
        var formCode = 'F0079';
        $http.post('portCosting/vessel', formCode).success(function(data) {
            $scope.defaultvesselist = data.vesselList;
            $scope.vesselist = data.vesselList;
             if(temp==0){
                $scope.dg.vessel=v;
                temp++;
            } 
            
        });
    };

    $scope.getVesselList();
    
     
    
       debugger
    var dgNo = $location.search().dgNo;
    if(dgNo == undefined){
    }else {
	
    $http.get('app/dangerousGoods/edit?dgId='+parseInt(dgNo)).success(function(result) {
        if (result.isEdit == false) {
            logger.logError("Please Try Again");
        } else {
            console.log(result)
            $scope.dg=result.setEditData;
            $scope.dg.vessel = result.setEditData.vessel;
            $scope.dg.voyage = result.setEditData.voyage;
            $scope.dg.pol = result.setEditData.pol;
            $scope.dg.pod = result.setEditData.pod;
            $scope.dg.files = result.files;
            
            v=result.setEditData.vessel.toString();
           voy=result.setEditData.voyage.toString() ;
        }
    }).error(function(data) {
        console.log("data" + data);
    });
    }
    

    
     
    LoadingSummaryService.dropDownList().then(function(result) {
        $scope.defaultvoyageList = result.data.voyageList;
        $scope.voyageList = result.data.voyageList;
        $scope.slotList = result.data.slotList;

        $http.get('booking/summary/stack').success(function(datas) {
            $scope.stackList = datas.stackList;
        });

    });

    $scope.$watch('dg.vessel', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $scope.getVoyage(newValue);
         } else {
            $scope.voyageList = $scope.defaultvoyageList;
             $scope.dg.voyage = ''
        }
    });
     
    $scope.$watch('dg.voyage', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $scope.getVessel(newValue);
            $scope.getVoyagePort(newValue);
            if(temp1==0){
                $scope.dg.vessel=voy;
                temp1++;
            }
        } else {
             $scope.voyageList = $scope.defaultvoyageList;
          
        }
    });

    $scope.getVoyage = function(vesselCode) {
        LoadingSummaryService.voyageList(vesselCode).then(function(result) {
            $scope.voyageList = result.data;
        });

    }
    $scope.getVoyagePort = function(voyageCode) {
        LoadingSummaryService.port(voyageCode).then(function(result) {
            $scope.voyagePolList = result.data.listPolList;
            $scope.voyagePodList = result.data.listPodList;
        });

    }
    $scope.getVessel = function(voyageCode) {
        LoadingSummaryService.vessel(voyageCode).then(function(result) {
            $scope.vessel = result.data[0].id;
        });
    }
    
  
    
    
    
    //add uplo;ad
    $rootScope.uploadFile = function(element) {
        $scope.excelfile = element.files[0];
    }
    $scope.files = []; 
    $scope.adduploadfiles = function() {
        var obj = []

        if ($scope.checkundefined($scope.excelfile)) {
            logger.logError("Please select the file");
        } else {
            obj = $filter('filter')($scope.dg.files, {
                filename : $scope.excelfile.name
            }, true);
        }

        if (obj != undefined && obj.length > 0) {
            logger.logError($scope.excelfile.name + " same file already added");
        } else {
            $scope.files.push($scope.excelfile);
            $scope.dg.files.push({
                filename : $scope.excelfile.name,
                filepath : '', 
            });

        }

    }
       
      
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
    
    
    $scope.deleteuploadfiles = function(filename) {
        $scope.tempfiles = [];
        $scope.tempfilename = [];
        angular.forEach($scope.files, function(row, index) {
            if (filename != row.name) {
                $scope.tempfiles.push(row);
            }

        });

        angular.forEach($scope.dg.files, function(row, index) {
            if (filename != row.filename) {
                $scope.tempfilename.push(row);
            }

        });
        $scope.files = $scope.tempfiles;
        $scope.dg.files = $scope.tempfilename;

    }
    
     $scope.checkundefined = function(value) {
        var invalid = false;
        if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
            invalid = true;
        }
        return invalid;

    }

    

    $scope.save = function(dgform,dg,status) {
        //ngDialog.openConfirm({template:'dgalert'}).then(function() {
        if (new validationService().checkFormValidity($scope.dgform)) {
          if($scope.dg.pol == $scope.dg.pod)
              {
              logger.logError("POL and POD should be different");
              }
          else{
              $scope.dg.status=status;
              $scope.dg.vessel= $scope.dg.vessel;
          $http.post('app/dangerousGoods/updateasreq', $scope.dg).success(function(result) {
                console.log("result" + result);
                if (result.success) {
								if ($scope.files.length > 0) {
						        for (var i = 0; i < $scope.files.length; i++) {
						            var frmData = new FormData();
						            frmData.append("file", $scope.files[i]);
        							frmData.append("dgno", $scope.dg.dgReqNo);
						            
						            $.ajax({
						                type: "POST",
						                url: "app/dangerousGoods/saveuploadfile",
						                data: frmData,
						                contentType: false,
						                processData: false,
						                success: function(result) {
						                    // Handle success
						                },
						                error: function(error) {
						                    // Handle error
						                }
						            });
						        }
						    }
                    logger.logSuccess("Request Sent Successfully!");
                    $state.go('app.operations.dangerousGoods.list');
                } else {
                    logger.logError("Error in save!");
                }
            }).error(function(result) {
                console.log("data" + result);l
            });
            }
      }
        else{
            toaster.pop('error', "Please fill the required fields", 
                    logger.getErrorHtmlNew($scope.dgform.$validationSummary), 555000, 'trustedHtml');
                       }
       // });
    };
    
    $scope.saveasDraft = function(dgform,dg,status) {
        if (new validationService().checkFormValidity($scope.dgform)) {
          if($scope.dg.pol == $scope.dg.pod)
              {
              logger.logError("POL and POD should be different");
              }
          else{
              $scope.dg.status=status;
              $scope.dg.vessel= $scope.dg.vessel;
          $http.post('app/dangerousGoods/updateasdraft', $scope.dg).success(function(result) {
                console.log("result" + result);
                if (result) {
							if ($scope.files.length > 0) {
						        for (var i = 0; i < $scope.files.length; i++) {
						            var frmData = new FormData();
						            frmData.append("file", $scope.files[i]);
                            		frmData.append("dgno", $scope.dg.dgReqNo);
						            
						            $.ajax({
						                type: "POST",
						                url: "app/dangerousGoods/saveuploadfile",
						                data: frmData,
						                contentType: false,
						                processData: false,
						                success: function(result) {
						                    // Handle success
						                },
						                error: function(error) {
						                    // Handle error
						                }
						            });
						        }
						    }
                    logger.logSuccess("Saved successfully!");
                    $state.go('app.operations.dangerousGoods.list');
                } else {
                    logger.logError("Error in save!");
                }
            }).error(function(result) {
                console.log("data" + result);l
            });
            }
      }
        else{
            toaster.pop('error', "Please fill the required fields", 
                    logger.getErrorHtmlNew($scope.dgform.$validationSummary), 555000, 'trustedHtml');
                       }
    };
    
    
    $scope.cancel = function() {
        $state.go('app.operations.dangerousGoods.list');
    };

 
});


app.factory('LoadingSummaryService', function($http) {

    return {
        dropDownList : function() {
            return $http.get('app/loadingSummary/dropDownList').then(function(result) {
                return result;
            });
        },
        voyageList : function(vesselCode) {
            var url = 'app/commonUtility/voyageList?vesselCode='+vesselCode;
            return $http.get(url).then(function(result) {
                return result;
            });
        },
        vessel : function(voyageCode) {
            var url = 'app/loadingSummary/vesselList?voyageCode=' + voyageCode;
            return $http.get(url).then(function(result) {
                return result;
            });
        },
        port : function(voyageCode) {
            var url = 'app/loadingSummary/voyagePort?voyageCode=' + voyageCode;
            return $http.get(url).then(function(result) {
                return result;
            });
        }
    }

});