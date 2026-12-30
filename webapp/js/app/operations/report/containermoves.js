'use strict';
app.controller('containerMovesCtrl', function(sharedProperties,$scope, $rootScope, $http, $location,$state, logger, $log, ngDialog, $modal, utilsService, $window,$filter){
    
    $scope.hideBreadcrumb=true;
    $scope.hideUploadIcon=true;
    
    $scope.contmove={
            activity_type:'',
            rotation:'',
            container_no:'',
            dischdt : '',
            loadt_dt : '',
            line:'',
            shipment_term:'',
            fpod:''
    }
    $scope.lineList = [];
    $scope.shipmentTermList = [];
    $scope.fpodList = [];
    
  //date picker
    $('#dischdt').datetimepicker({
        format : 'DD/MM/YYYY'
    })
    
      //date picker
    $('#loadt_dt').datetimepicker({
        format : 'DD/MM/YYYY'
    })
    /*$scope.activitytypeList=[{
                            id:'LOAD',
                            text:'LOAD'
                         },
                         {
                             id:'DISCH',
                             text:'DISCH'
                          }]*/
    
    $scope.upload = function() {
        ngDialog.close();
        $('#uploadfile').attr('disabled', true);
        ngDialog.open({
            template : 'ContainerMoveUpload',
            scope : $scope
        });
    };
    
    $http.get('app/transDisLoad/linetypelist').success(function(datas) {
        $scope.lineList = datas;
    }).error(function(data) {

    });
    
    $http.get('app/transDisLoad/shipmentTermlist').success(function(datas) {
        $scope.shipmentTermList = datas;
    }).error(function(data) {

    });
    
    $http.get('app/transDisLoad/cntrMoveFpodList').success(function(datas) {
        $scope.fpodList = datas;
    }).error(function(data) {

    });
    
    $http.post('app/transDisLoad/contMovereportDesign').success(function(data) {

        $scope.messageHeaderList = data.headerList;
        $scope.columnHeader = data.headerList;
    }).error(function(data) {
        logger.logError("Error Please Try Again");
    });
    $scope.closeFileDialog=function(){
        ngDialog.close();
    }
    
    $scope.isCollapsed=true;
    
    $scope.search=function (){
        
        $http.post('app/transDisLoad/getContainerMoves',$scope.contmove).success(function(data) {

            $scope.rowCollection = data.containerMovesBean;
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }
    $scope.search();
    
    $scope.reset=function(){
        $scope.contmove={
                activity_type:'',
                rotation:'',
                container_no:''
        }
        $scope.search();
        
    }
  $rootScope.uploadFile = function(element) {
        
        $scope.excelfile = element.files[0];
    };
    
    $rootScope.uploadnewSlotMessage = function() {
    
        var excelfile = $scope.excelfile;
        var fileExtension = excelfile.name;
        var fName = [];
      $('#LoadingIndicator').css("display","block");
        var frmData = new FormData();
        frmData.append("file", excelfile);
        $.ajax({
            type : "POST",
            url : "app/transDisLoad/contMoveUploadfile",
            data : frmData,
            contentType : false,
            processData : false,
            success : function(result) {
                if (result.success) {
                    $('#uploadfile').attr('disabled', false);
                    $('#LoadingIndicator').css("display","none");
                    logger.logSuccess(result.message);
                } else {
                    $('#uploadfile').attr('disabled', false);
                    $('#LoadingIndicator').css("display","none");
                    logger.logError(result.message);
                }
                ngDialog.close();
            }

        });
        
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

    }
    
    $scope.isExportingData = false;
    $scope.exportExcel=function(){
        console.log("rowCollection");
        console.log($scope.excelBean);
        
        if ($scope.isExportingData) {
        logger.logError("Export in progress. Please wait!");
        return;
    }
    
    
      if (!$scope.contmove.activity_type && !$scope.contmove.rotation && !$scope.contmove.container_no &&
        !$scope.contmove.dischdt && !$scope.contmove.loadt_dt && !$scope.contmove.line &&
        !$scope.contmove.shipment_term && !$scope.contmove.fpod) {
        logger.logError("Please select at least one field before exporting.");
        return;
    }
     $scope.isExportingData = true;
        
        $scope.contmove.dischdt = $('#dischdt').val();
        $scope.contmove.loadt_dt = $('#loadt_dt').val();
        
              $http.post("app/transDisLoad/generateExcel",$scope.contmove).success(function(response) {
                             $('#containerExport').append('<a id="tbExcelExport" stype="display:none" href="filePath/ContainerMoves.xlsx" download="ContainerMoves.xlsx"></a>');
                                      $("#tbExcelExport").bind('click', function() {
                                      });
                                      $('#tbExcelExport').simulateClick('click');
                      			$scope.isExportingData = false;
                               }).error(function(result) {
                                   logger.logError("Error Please Try Again");
                                    $scope.isExportingData = false;
                               });
                                             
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

    }  



});
