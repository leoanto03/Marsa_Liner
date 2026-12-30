'use strict';
app.controller('proformaScheduleCtrl', function($scope, $rootScope, $http, $location,$timeout,$filter, logger, $log, ngDialog, $modal, utilsService, sharedProperties, $state, $controller) {
    $scope.dataLoopCount = 0;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.updatedData = [];
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.rowCollectionlist = [];
    $scope.listdetails = [];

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
        sector:'', 
        files	: [],
        };
    
$scope.reset = function() {
        $scope.vesselchar = {
            vesselCode: '',
        charterfromdate: '',
        chartertodate: '',
        charteramount: ''
        };
    }
  $scope.detailList = [{  
	files : [],
 }]  

$scope.polList = [];
$http.get('app/commonUtility/getPort').success(function(datas) {
    $scope.polList = datas.commonUtilityBean;
});

$http.get('app/commonUtility/getSector').success(function(datas) {
    $scope.serviceList=[];
    $scope.serviceList = datas.commonUtilityBean;
});



////upload
$scope.upload = false;

$rootScope.uploadFile = function(element) {
	
    for(var i=0;i<element.files.length;i++){
	    $scope.excelfile = element.files[i];
	    
		 }

}
 

	//add uplo;ad
    $rootScope.uploadFile = function(element) {
        $scope.excelfile = element.files[0];
    }
    $scope.files = [];
    $scope.addFile = function(index) {
    if ($scope.checkundefined($scope.excelfile)) {
        logger.logError("Please select the file");
    } else {
        // Check if 'files' array exists for the current index, if not, initialize it
        if (!$scope.listdetails[index].files) {
            $scope.listdetails[index].files = [];
        }

        var obj = $filter('filter')($scope.listdetails[index].files, {
            filename: $scope.excelfile.name
        }, true);

        if (obj != undefined && obj.length > 0) {
            logger.logError($scope.excelfile.name + " same file already added");
        } else {
            $scope.files.push($scope.excelfile);
            $scope.listdetails[index].files.push({
                filename: $scope.excelfile.name,
                filepath: '', 
            });
        }
    }
}
 
    
 $scope.deleteuploadfiles = function(index,filename) {
        $scope.tempfiles = [];
        $scope.tempfilename = [];
        angular.forEach($scope.files, function(row, index) {
            if (filename != row.name) {
                $scope.tempfiles.push(row);
            }

        });

        angular.forEach($scope.listdetails[index].files, function(row, index) {
            if (filename != row.filename) {
                $scope.tempfilename.push(row);
            }

        });
        $scope.files = $scope.tempfiles;
        $scope.listdetails[index].files = $scope.tempfilename;

    }

    
     $scope.checkundefined = function(value) {
        var invalid = false;
        if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
            invalid = true;
        }
        return invalid;

    }
    
    
    $scope.newUploadfun = function(id, index) {
    if ($scope.files.length > 0) {
		var respCnt =0;
        for (var i = 0; i < $scope.files.length; i++) {
            var frmData = new FormData();
            frmData.append("file", $scope.files[i]);
            frmData.append("id", id);
            
            $.ajax({
                type: "POST",
                url: "app/serviceMaster/saveuploadfile",
                data: frmData,
                contentType: false,
                processData: false,
                success: function(result) {
				respCnt++;
				logger.logSuccess("Uploaded successfully!");
				if(respCnt==$scope.files.length){
					$state.reload();
				}
//                    if(result.success == true){
//						$scope.getlist();
//					}
                },
                error: function(error) {
                    // Handle error
                }
            });
        }
//        $scope.getlist();
    }else{
	 logger.logError('Please Add the file');
}
};



  
 
    $scope.getlist = function() {

        $scope.listdetails = [];
          var url = 'app/serviceMaster/getproformaScheduleList';
        $http.post(url).success(function(data) {
            if (data.success == true) {
                for(var i=0;i<data.lServiceMasterBean.length;i++){
                    if(data.lServiceMasterBean[i].validFrom != null){
                        data.lServiceMasterBean[i].commenceDate = "Y"
                    }else{
                        data.lServiceMasterBean[i].commenceDate = "N"
                    }
                    if(data.lServiceMasterBean[i].validTill != null){
                        data.lServiceMasterBean[i].completionDate = "Y"
                    }else{
                        data.lServiceMasterBean[i].completionDate = "N"
                    }
                }
                 $scope.listdetails =  data.lServiceMasterBean ;

                sharedProperties.setObject($scope.emptyObject);
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        $scope.offsetCount = $scope.offsetCount + $scope.limitCount;
    };
    $scope.getlist();
    
    
    $scope.exportExcel = function(id){  
        $http.post('app/serviceMaster/exportExcel?id='+id).success(function(data) {
            if(data){
                debugger;
                $("#excel").bind('click', function() {
                });
                $('#excel').simulateClick('click');
                logger.logSuccess("Exported successfully!");
            }else{
                logger.logError("Failed to export");
            }
        }); 
    }
    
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
    

    $scope.deleteRow = function(id, index) {
        ngDialog.openConfirm().then(function() {
            var myURL = 'app/serviceMaster/deleteproformaSchedule';
            $http({
                method: 'post',
                url: myURL,
                data: id,
            }).success(function(data) {
                if (data == true) {
                    var tableData = $scope.rowCollection;
                    $scope.rowCollection.splice(index, 1);
                    logger.logSuccess("deleted successfully");
                    $state.reload();
                } else {
                    logger.logError("Error in Delete!");
                }
            }).error(function(data) {

                logger.logSuccess("Error in Delete!");
            });
        });

    };
    
    
    $scope.save = function(sailingsReport,sailingsReportForm) {
        
        if(sailingsReport.validFrom != null && sailingsReport.validFrom != "" &&
            sailingsReport.validTill != null && sailingsReport.validTill != "" &&
            sailingsReport.versionNo != null && sailingsReport.versionNo != ""){
            $http.post('app/serviceMaster/saveproformaSchedule?id='+sailingsReport.id +'&validfrom=' +sailingsReport.validFrom + 
                    '&validtill=' +sailingsReport.validTill+'&versionNo=' +sailingsReport.versionNo).success(function(data) {
                if(data.message == "Saved Successfully"){
                    $scope.getlist();
                    logger.logSuccess(data.message);
                 }else{
                    logger.logError(data.message);
                }
            }); 
        }else{
            logger.logError("Please fill the Input Fields.");
        }
        
        

    };

    
    $rootScope.uploadFile = function(element){
        $scope.excelfile = element.files[0];
    }
  $scope.fileUpload=function(sector,index){
        ngDialog.close();
        
        if($scope.portmemo.sector != ""){
            ngDialog.open({
                template : 'fileModal',
                scope :$scope
            });
        }else{
            logger.logError("Please selete the sector to upload"); 
        }
        
    };
      $rootScope.uploadVesselCharter =function(){
         ngDialog.close();
         var excelfile=$scope.excelfile;
         var fileExtension= excelfile.name;
         var fName=[];
         fName=fileExtension.split(".");
   
                 var frmData=new FormData();
                 frmData.append("file",excelfile);
                 frmData.append("sector", $scope.portmemo.sector);
                 $.ajax({
                     type : "POST",
                     url : "app/serviceMaster/uploadfile",
                     data : frmData,
                     contentType: false,
                     processData: false,
                     success : function(result) {
                         if(result.success){  
                             if(result.message == "File Uploaded successfully"){
                                   logger.logSuccess(result.message);
                                   $scope.getlist();
                               }else{
                                   logger.logError(result.message);
                               }  
                           }else{
                             logger.logError(result.message);    
                         }
                         
                         }
                    
                 });
           
             
         
     }
         $rootScope.closeFileDialog = function() {
        ngDialog.close();
     };
 
 
 // upload in list table 
     
     $scope.fileUploadNew = function(rowObject) {
         var isOpenModal = true;
         $scope.tempRowObject = rowObject;
         if (isOpenModal) {
             ngDialog.close();
             ngDialog.open({
                 template : 'bookiFileUpload',
                 scope : $scope
             });
         }

     }
     
      
     $rootScope.uploadBookFile = function() {
         ngDialog.close();
         var excelfile = $scope.excelfile;
         if(excelfile!=undefined && excelfile!=null){
         var fileExtension = excelfile.name;
         var fName = [];
         fName = fileExtension.split(".");
                  var frmData = new FormData();
                 frmData.append("file", excelfile);
                 frmData.append("sector",$scope.tempRowObject.sectorName); 
                 frmData.append("id",$scope.tempRowObject.id); 
                 $.ajax({
                     type : "POST",
                     url : "app/serviceMaster/uploadfileNew",
                     data : frmData,
                     contentType : false,
                     processData : false,
                     success : function(result) {
                         if (result.success) {
                             //$scope.tempRowObject.docFile = result.headerDetails.docFile;
                             logger.logSuccess('Uploaded Sucessfully!');
                             $scope.getlist();
                         } else {
                             logger.logError('Unable to upload');
                         }

                     }

                 });
 
         }else{
             logger.logError('File not valid!');
         }
     }
     
 
   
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
    
