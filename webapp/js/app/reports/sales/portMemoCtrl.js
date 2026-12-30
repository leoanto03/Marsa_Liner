'use strict';
app.controller('portMemoCtrl', function($scope, $rootScope, $http, $location,$timeout, logger, $log, ngDialog, $modal, utilsService, sharedProperties, $state, $controller) {
    $scope.dataLoopCount = 0;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.updatedData = [];
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.rowCollectionlist = [];

    //** ********Add,Edit and Delete******** *//*
    $scope.add = function() {
        $scope.isAdd = true;
        $location.path("/reports/vesselchartAdd");

    };

    $scope.editRow = function(charterid, index) {

        sharedProperties.setObject(charterid);
        $state.go("app.reports.vesselchartEdit");
    };
        $scope.portmemo = {
        vesselCode: '',
        charterfromdate: '',
        chartertodate: '',
        charteramount: '',
        portName:''
        };
    
$scope.reset = function() {
        $scope.vesselchar = {
            vesselCode: '',
        charterfromdate: '',
        chartertodate: '',
        charteramount: ''
        };
    }
    

$scope.polList = [];
$http.get('app/commonUtility/getPort').success(function(datas) {
    $scope.polList = datas.commonUtilityBean;
});

    $scope.getlist = function() {

        $scope.rowCollection = [];
        var url = 'app/vesselcharter/getPortMemolist?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
        $http.post(url).success(function(data) {
            if (data.success == true) {
                $scope.rowCollection = $scope.rowCollection.concat(data.vesselcharterbean);

                sharedProperties.setObject($scope.emptyObject);
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        $scope.offsetCount = $scope.offsetCount + $scope.limitCount;
    };
    $scope.getlist();
    
    
    
    
    $scope.downloadNewFile = function(id) {
        $("#tbnewExport" + id).bind('click', function() {
             //alert('clicked');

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
    

    $scope.deleteRow = function(portmemoId, index) {
        ngDialog.openConfirm().then(function() {
            var myURL = 'app/vesselcharter/deletePortMemo';
            $http({
                method: 'post',
                url: myURL,
                data: portmemoId,
            }).success(function(data) {
                if (data == true) {
                    var tableData = $scope.rowCollection;
                    $scope.rowCollection.splice(index, 1);
                    logger.logSuccess("deleted successfully");
                    $state.reload();
                } else {
                    logger.logError("You Can't Delete this Record, Related Data Exist");
                }
            }).error(function(data) {

                logger.logSuccess("Error in Delete!");
            });
        });

    };

    
     $rootScope.uploadFile = function(element){
      $scope.excelfile = element.files[0];
  }
$scope.fileUpload=function(){
      ngDialog.close();
      ngDialog.open({
          template : 'fileModal',
          scope :$scope
      });
  };
    $rootScope.uploadVesselCharter =function(){
       ngDialog.close();
       var excelfile=$scope.excelfile;
       var fileExtension= excelfile.name;
       var fName=[];
       fName=fileExtension.split(".");
 
               var frmData=new FormData();
               frmData.append("file",excelfile);
               $.ajax({
                   type : "POST",
                   url : "app/vesselcharter/portMemoUploadfile",
                   data : frmData,
                   contentType: false,
                   processData: false,
                   success : function(result) {
                       if(result.success){
                           logger.logSuccess(result.message);
                           $scope.getlist();
                       }else{
                           logger.logError(result.message);    
                       }
                       
                       }
                  
               });
         
           
       
   }
       $rootScope.closeFileDialog = function() {
      ngDialog.close();
   };
   
   
   $scope.export = function(vesselchar) {

        if($scope.portmemo.portName != null && $scope.portmemo.portName != ""){
              
        console.log("data");
        console.log($scope.vesselchar);
        $http.post("app/vesselcharter/exportExcel", $scope.portmemo).success(function(response) {

            if (response) {
                ;
                $("#vesselcharterExport").bind('click', function() {
                });
                $('#vesselcharterExport').simulateClick('click');
                logger.logSuccess("Exported successfully!");
            } else {
                logger.logError("Failed to export");
            }

        }).error(function(result) {
            logger.logError("Error Please Try Again");
        });
        $.fn.simulateClick = function() {
            return this.each(function() {
                if ('createEvent' in document) {
                    var doc = this.ownerDocument, evt = doc.createEvent('MouseEvents');
                    evt.initMouseEvent('click', true, true, doc.defaultView, 1, 0, 0, 0, 0, false, false, false, false, 0, null);
                    this.dispatchEvent(evt);
                } else {
                    this.click(); 
                }
            });
        }

       }else{
           logger.logError("Please Select Port!");
       }

    }
    
    $scope.viewReport = function() {
        
       console.log("data");
        console.log($scope.vesselchar);
       
               
                $http.post('app/vesselcharter/viewReport', $scope.vesselchar).success(function(datas) {
                    console.log(datas.lVesselCharterBean);
                    if(datas.success==true && datas.lVesselCharterBean.length>0){
                        $scope.rowCollectionlist =[];
                        $scope.rowCollectionlist = datas.lVesselCharterBean;
                    }else{
                        $scope.rowCollection =[];
                        logger.logError("No Records Found!...");
                    }
                }).error(function(data) {
        
                });
        
             
    };
   

});

app.controller('vesselCharterAddCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, sharedProperties, $state, $controller, toaster,validationService)
 {
    $scope.dataLoopCount = 0;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.updatedData = [];
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.disabled = false;

    $scope.portiso = [];
    $scope.cancel = function() {
        $location.path("/reports/vesselchart");
    };

    $scope.reset = function() {
        $scope.vesselchar = {
            vesselCode: '',
        charterfromdate: '',
        chartertodate: '',
        charteramount: ''
        };
    }

 $scope.getDropdownList = function() {
    $http.get('app/commonUtility/getVesselList').success(function(datas) {
        $scope.vesselList = datas;
    })
     }
    
 
    
   
    $scope.getDropdownList();
    $scope.vesselchar = {
        vesselCode: '',
        charterfromdate: '',
        chartertodate: '',
        charteramount: ''
        

    }
 $scope.save = function(vesselchar) {
        if ($scope.vesselchar.vesselCode != undefined && $scope.vesselchar.vesselCode != '' && $scope.vesselchar.vesselCode != null) {
            if ($scope.vesselchar.charterfromdate != undefined && $scope.vesselchar.charterfromdate != '' && $scope.vesselchar.charterfromdate != null) {
                if ($scope.vesselchar.chartertodate != undefined && $scope.vesselchar.chartertodate != '' && $scope.vesselchar.chartertodate != null) {
                    if ($scope.vesselchar.charteramount != undefined && $scope.vesselchar.charteramount != '' && $scope.vesselchar.charteramount != null) {

                        
                        $scope.savefunction(vesselchar);

                    } else {
                        logger.logError("Please Fill the Amount ...!");
                    }

                } else {
                    logger.logError("Please Fill the ToDate ...!");
                }

            } else {
                logger.logError("Please Fill the FromDate ...!");
            }
        } else {
            logger.logError("Please Fill the vesselCode ...!");
        }


    }
$scope.savefunction = function(vesselchar) {
        console.log("on save");
        console.log($scope.vesselchar);
     
        $http.post('app/vesselcharter/save', $scope.vesselchar).success(function(result) {
            if (result.success == true) {
                logger.logSuccess("Saved successfully");
                $location.path("/reports/vesselchart");

            } else {
                if (result.errors != '') {
                    logger.logError(result.errors);
                } else {
                    logger.logError("Not Saved!");
                }

            }
        }).error(function(result) {

        });
    }

    


     });
app.controller('vesselCharterEditCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, sharedProperties, $state, $controller, toaster,validationService)
 {
    $scope.dataLoopCount = 0;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.updatedData = [];
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.disabled = false;

    $scope.portiso = [];
    $scope.cancel = function() {
        $location.path("/reports/vesselchart");
    };
    
     $scope.edit = true;

    $scope.charterid = sharedProperties.getObject();

    $scope.reset = function() {
        $scope.vesselchar = {
            vesselCode: '',
        charterfromdate: '',
        chartertodate: '',
        charteramount: ''
        };
    }

 $scope.getDropdownList = function() {
    $http.get('app/commonUtility/getVesselList').success(function(datas) {
        $scope.vesselList = datas;
    })
     }
    
 
    
   
    $scope.getDropdownList();
    $scope.vesselchar = {
        vesselCode: '',
        charterfromdate: '',
        chartertodate: '',
        charteramount: '',
        charterid:''
        

    }
    
    
    var charterid = $scope.charterid;
    if (charterid == undefined) {
        var vesselCode = $scope.vesselchar.vesselCode;
        var password = $scope.vesselchar.charterfromdate;
        var chartertodate = $scope.vesselchar.chartertodate;
         var charteramount = $scope.vesselchar.charteramount;
        var charterid = $scope.vesselchar.charterid;

        $scope.vesselchar.edit = false;
    } else {
        $http.post('app/vesselcharter/edit', charterid).success(function(result) {

            if (result.edit == false) {
                logger.logError("Please Try Again");
            } else {

                console.log(result);
                $scope.vesselchar.vesselCode = result.vesselCode;
                $scope.vesselchar.charterfromdate = result.charterfromdate;
                $scope.vesselchar.chartertodate = result.chartertodate;
                 $scope.vesselchar.charteramount = result.charteramount;
                $scope.vesselchar.charterid = result.charterid;
                


                $scope.vesselchar.edit = true;

            }

        }).error(function(data) {
            console.log("data" + data);
        });

    }
 $scope.update = function(vesselchar) {
        if ($scope.vesselchar.vesselCode != undefined && $scope.vesselchar.vesselCode != '' && $scope.vesselchar.vesselCode != null) {
            if ($scope.vesselchar.charterfromdate != undefined && $scope.vesselchar.charterfromdate != '' && $scope.vesselchar.charterfromdate != null) {
                if ($scope.vesselchar.chartertodate != undefined && $scope.vesselchar.chartertodate != '' && $scope.vesselchar.chartertodate != null) {
                    if ($scope.vesselchar.charteramount != undefined && $scope.vesselchar.charteramount != '' && $scope.vesselchar.charteramount != null) {

                        
                        $scope.savefunction(vesselchar);

                    } else {
                        logger.logError("Please Fill the Amount ...!");
                    }

                } else {
                    logger.logError("Please Fill the ToDate ...!");
                }

            } else {
                logger.logError("Please Fill the FromDate ...!");
            }
        } else {
            logger.logError("Please Fill the vesselCode ...!");
        }


    }
$scope.savefunction = function(vesselchar) {
        console.log("on save");
        console.log($scope.vesselchar);
     $scope.vesselchar.charterid = $scope.charterid;
        $http.post('app/vesselcharter/update', $scope.vesselchar).success(function(result) {
            if (result.success == true) {
                logger.logSuccess("Saved successfully");
               $location.path("/reports/vesselchart");

            } else {
                if (result.errors != '') {
                    logger.logError(result.errors);
                } else {
                    logger.logError("Not Saved!");
                }

            }
        }).error(function(result) {

        });
    }

    


     });
    
