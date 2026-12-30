
app.controller('uploadfilesCtrl', function($scope, $rootScope, $controller,sharedProperties, validationService, toaster, $http, $location, $state, logger, $log, ngDialog, $modal, utilsService, $window, $filter, $stateParams) {

    $scope.voyageList = [];
    $scope.vesselList = [];
    $scope.portList = [];
    $scope.translo = {
        vessel_name : '',
        agent_voyage_number : '',
        containerNo : '',       
        rotation_number : '',
        tvessel_name:'',
        tagent_voyage_number:'',
        origin_port:'',
        distination_port:''
    }
    $scope.helpVideo = function() {
        ngDialog.close();
        ngDialog.open({
            template : 'TransDischargeHelpModal',
            scope : $scope,
            controller : $controller('TransDischargeHelpCtrl', {
                $scope : $scope
            })
        });
    };
$scope.resetData=function(){
    $scope.translo = {
            vessel_name : '',
            agent_voyage_number : '',
            containerNo : '',       
            rotation_number : '',
            tvessel_name:'',
            tagent_voyage_number:''
        }
    $scope.transDisLoad=[];
}
    $scope.exportTblExcelfile = function() {
            
        $scope.obj={
                vessel:$scope.translo.vessel_name,
                voyage:$scope.translo.agent_voyage_number,
                tvessel:$scope.translo.tvessel_name,
                tvoyage:$scope.translo.tagent_voyage_number,
                port:'',
                fromdate:'',
                todate:'',
                containerNo:$scope.translo.containerNo,
                shipmentterms:'',
                pol:'',
                pod:'',
                crvessel:'',
                crvoyage:'',
                typeoffile:'',
                rotation:$scope.translo.rotation_number,
                origin_port:$scope.translo.origin_port,
                distination_port:$scope.translo.distination_port
        }
        
          /*  if( $scope.translo.vessel_name =='' && $scope.translo.agent_voyage_number ==''){
                logger.logError("Select search Criteria");
            }else if($scope.translo.vessel_name =='' ){
                logger.logError("Select Vessel");
            }
            else if($scope.translo.agent_voyage_number =='' ){
                logger.logError("Select Voyage");
            }
            else{ */
                var d = new Date();
                var n = d.getMinutes();
                var s = d.getSeconds();
                var mon=Number(d.getMonth())+1;
                var day=d.getDate();
                var yr=d.getFullYear();
                var ms=d.getMilliseconds();
                
                $scope.filename="DISC_VERESK_DETAIL"+day+""+mon+""+yr+""+n+""+s+""+ms+".xlsx";
                
                $scope.obj.filename="DISC_VERESK_DETAIL"+day+""+mon+""+yr+""+n+""+s+""+ms;
              
            
                $http.post('app/transSummary/tblfile',$scope.obj).success(function(result) {
                    $('#exportXl').remove();
                    $('.test').append('<div id="exportXl"></div>');
                  var file='<a id="tbExcelExport" stype="display:none" href="filePath/'+$scope.filename+'" download="'+$scope.filename+'"></a>'
                        
                           $('#exportXl').append(file);
                           $("#tbExcelExport").bind('click', function() {
                           });
                           $('#tbExcelExport').simulateClick('click');
                    
                    }).error(function(data) {
                        logger.logError("Error Please Try Again");
                    });
        /* }*/
            
        }
    

    $scope.exportExcelfile = function() {
            
        $scope.obj={vessel:$scope.translo.vessel_name,
                voyage:$scope.translo.agent_voyage_number,
                tvessel:$scope.translo.tvessel_name,
                tvoyage:$scope.translo.tagent_voyage_number,
                port:'',
                fromdate:'',
                todate:'',
                containerNo:$scope.translo.containerNo,
                shipmentterms:'',
                pol:'',
                pod:'',
                crvessel:'',
                crvoyage:'',
                typeoffile:'',
                rotation:$scope.translo.rotation_number,
                origin_port:$scope.translo.origin_port,
                distination_port:$scope.translo.distination_port,
                tsdlfromdate:$scope.translo.tsdlfromdate,
                tsdltodate:$scope.translo.tsdltodate,
        }
        
          /*  if( $scope.translo.vessel_name =='' && $scope.translo.agent_voyage_number ==''){
                logger.logError("Select search Criteria");
            }else if($scope.translo.vessel_name =='' ){
                logger.logError("Select Vessel");
            }
            else if($scope.translo.agent_voyage_number =='' ){
                logger.logError("Select Voyage");
            }
            else{ */
                
                var d = new Date();
                var n = d.getMinutes();
                var s = d.getSeconds();
                var mon=Number(d.getMonth())+1;
                var day=d.getDate();
                var yr=d.getFullYear();
                var ms=d.getMilliseconds();
                if($scope.shipmentterms!=undefined){
                $scope.translo.shipmentterms =$scope.shipmentterms.toString().split(",").join("','");
                }
                
                $scope.filename="TSDL_EXCEL"+day+""+mon+""+yr+""+n+""+s+""+ms+".xlsx";
                
                $scope.obj.filename="TSDL_EXCEL"+day+""+mon+""+yr+""+n+""+s+""+ms;
                
            
                $http.post('app/transDisLoad/exportExcel',$scope.obj).success(function(result) {
                    $('#exportXl').remove();
                    $('.test').append('<div id="exportXl"></div>');
                  var file='<a id="tbExcelExport" stype="display:none" href="filePath/'+$scope.filename+'" download="'+$scope.filename+'"></a>'
                        
                           $('#exportXl').append(file);
                           $("#tbExcelExport").bind('click', function() {
                           });
                           $('#tbExcelExport').simulateClick('click');
                    
                    }).error(function(data) {
                        logger.logError("Error Please Try Again");
                    });
             
       /*  }*/
            
        }

    $scope.dropdown = function() {

        var formCode = $('#form_code_id').val();
        $http.post('portCosting/vessel', formCode).success(function(data) {
            $scope.vesselList = data.vesselList;
        });
        $http.get('app/customerRateRequest/polport').success(function(datas) {
            
            $scope.portList = datas.commonUtilityBean; 
     
        }).error(function(data) {

        });
    }

    $scope.dropdown();

    $scope.$watch('translo.vessel_name', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $http.get('app/commonUtility/voyageList?vesselCode='+newValue).success(function(data) {
                $scope.voyageList = data;
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        } else {

            $scope.voyageList = [];
            $scope.translo.voyage = '';
        }
    });
    $scope.transDisLoad = [];
    $scope.columnHeader = [];
    $scope.getData = function() {
        $http.post('app/transDisLoad/listNew', $scope.translo).success(function(data) {
            $scope.transDisLoad = [];
            $scope.transDisLoad = data.transDischargeLoadDtlBean;

        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }
 
    $http.post('app/transDisLoad/reportDesign').success(function(data) {

        $scope.messageHeaderList = data.headerList;
        $scope.columnHeader = data.headerList;
    }).error(function(data) {
        logger.logError("Error Please Try Again");
    });
    $scope.slotchkAll = false;
    $scope.checkSlotMsgAll = function(slotMessageItems, selectedAll) {
        if (selectedAll) {
            $scope.selectedAll = true;
        } else {
            $scope.selectedAll = false;
        }

        angular.forEach($scope.transDisLoad, function(slot) {
            slot.select = $scope.selectedAll;
        });

    };

    $scope.slotchk = false;
    $scope.checkSlotMsg = function(chkMsgSlot,selectedAll) {
        if (chkMsgSlot == true) {
            selectedAll= true;
        } else {
            selectedAll= false;
        }
    };
    $scope.fileNewUpload = function() {
        ngDialog.close();
        $('#uploadfile').attr('disabled', true);
        ngDialog.open({
            template : 'fileNewModal',
            scope : $scope
        });
    };
    $scope.checkundefined=function(value){
        var invalid=false;
        if(value==undefined || value=='undefined' || value==null || value=='null' || value=='' ){
            invalid=true;
        }
        return invalid;
        
    }
    $rootScope.uploadnewSlotMessage = function() {
        ngDialog.close();
        var excelfile = $scope.excelfile;
        var fileExtension = excelfile.name;
        var fName = [];
        $('#uploadfile').attr('disabled', false);
        var frmData = new FormData();
        frmData.append("file", excelfile);
        $.ajax({
            type : "POST",
            url : "app/transDisLoad/uploadfileNew",
            data : frmData,
            contentType : false,
            processData : false,
            success : function(result) {
                if (result.success) {
                    if(!$scope.checkundefined(result.code)){
                        ngDialog.openConfirm({            
                            template:
                                
                   ' <div class="modal-header">CONFIRMATION</div> '+
                                '  <div class="row"> '+
                                '  <div class="col-lg-12"> '+
                                '   <div class="col-lg-12">  Check Digit empty in rows ('+result.code+') .Do you want to Continue?'+                                 
                                '    </div> '+
                                '   </div>  '+
                                '  </div> '+
                                '  <div class="modal-footer">'+ 
                                '    <button class="btn btn-info" type="button" ng-click="confirm()">YES</button>'+
                                '   <button class="btn btn-danger" ng-click="closeThisDialog()">NO</button>'+
                                '  </div>'
                                 ,
                            plain: true,
                            scope:$scope           
                        }).then(function(value){
                            var obj={bean:result.bean};
                            $http.post('app/transDisLoad/insertNew', obj).success(function(data) {
                                if (data.success == true) {
                                    
                                    logger.logSuccess(data.message);
                              
                                } else {
                                    logger.logError(data.message);
                                }

                            }).error(function(data) {
                                logger.logError("Error Please Try Again");
                            });  
                        },function(reject){
                       
                        });
                    }else{
                        logger.logSuccess(result.message);
                    } 
                 
                    
                   
                } else {
                    logger.logError(result.message);
                }
               
            }

        });

    }

    $rootScope.uploadFile = function(element) {
        
        $scope.excelfile = element.files[0];
    }
    $scope.downloadNewFile = function() {
        $("#tbnewExport").bind('click', function() {
            //  alert('clicked');

        });
        $('#tbnewExport').simulateClick('click');
    }
    $rootScope.closeFileDialog = function() {
        ngDialog.close();
        $('#uploadfile').attr('disabled', false);
    };
    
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

});


app.controller('TransDischargeHelpCtrl', function($scope, $http, ngDialog, logger, $location) {

    $scope.closeHelpDialog = function() {
        ngDialog.close();
    };
});
