'use strict';
    app.controller('surveyorreportController', function($scope, $rootScope,$http, logger, $log, ngDialog, $modal, $window,$location,$filter) {
	
	    $scope.itemsByPage = 150;
        $scope.surveyorData={
                fromDate:'',
                toDate:'',
                surveyor:''
             }
        $scope.rowCollection = [];
        
        $('#su_fromDate').datetimepicker({
            format : 'DD/MM/YYYY'
        });
        
        $('#su_toDate').datetimepicker({
            format : 'DD/MM/YYYY'
        });               
        
        $http.get('app/manageSurveyor/getSurveyorName').success(function(datas) {
            
            debugger;
            
            $scope.surveyorList = datas;
            }).error(function(datas) {
        }); 
        
        $scope.viewProfitLoss = function(){
            $scope.surveyorData.fromDate = $('#fromDate').val();
            $scope.surveyorData.toDate = $('#toDate').val();
            
            $http.post('bunkerSurveyor/notification/surveyorReportlist',$scope.surveyorData).success(function(datas) {
                debugger;
                
                $scope.rowCollection  = datas.surveyorNotificationList;
               // $scope.populateProfitAndLossGrid(datas.surveyorNotificationList);
                console.log(datas);
                }).error(function(datas) {
            });
        }
        
        $scope.exportPLExcel = function(){
            $scope.surveyorData.fromDate = $('#fromDate').val();
            $scope.surveyorData.toDate = $('#toDate').val();
            $http.post('app/profitloss/exportPLExcel',$scope.surveyorData).success(function(data) {
                if(data){
                    debugger;
                    $("#PLExport").bind('click', function() {
                    });
                    $('#PLExport').simulateClick('click');
                    logger.logSuccess("Exported successfully!");
                }else{
                    logger.logSuccess("Failed to export");
                }
                }).error(function(datas) {
            });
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
        
        $scope.populateProfitAndLossGrid = function(cListData){
            debugger;
            $("#plReportGrid").jqGrid({
                data: cListData,
                datatype: "local",
                multiboxonly: true,
                autowidth: true,
                height: '100%',
                rowList: [10,20,30],
                multiselect: true,
                loadonce: true,
                gridview:true,
                colNames:['bunkerRefNo','manageName','port','purchaseOrderNo','requestNo','supplierCode','supplierDate',
                          'supplierName','supplyDate','vesselId','voyage'],
                colModel:[
                          {name:'bunkerRefNo',index:'bunkerRefNo', width:350, align:"left",searchoptions:{sopt:['cn']}},
                          {name:'manageName',index:'manageName', width:500, align:"left",searchoptions:{sopt:['cn']},hidden:false},
                          {name:'port',index:'port', width:350, searchoptions:{sopt:['cn']},hidden:false},
                          {name:'purchaseOrderNo',index:'purchaseOrderNo', width:350, searchoptions:{sopt:['cn']},hidden:false},
                          {name:'requestNo',index:'requestNo', width:350, searchoptions:{sopt:['cn']},hidden:false},
                          {name:'supplierCode',index:'supplierCode', width:350, searchoptions:{sopt:['cn']},hidden:false},
                          {name:'supplierDate',index:'supplierDate', width:350, searchoptions:{sopt:['cn']},hidden:false},
                          {name:'supplierName',index:'supplierName', width:350, searchoptions:{sopt:['cn']},hidden:false},
                          {name:'supplyDate',index:'supplyDate', width:350, searchoptions:{sopt:['cn']},hidden:false},
                          {name:'vesselId',index:'vesselId', width:350, searchoptions:{sopt:['cn']},hidden:false},
                          {name:'voyage',index:'voyage', width:350, searchoptions:{sopt:['cn']},hidden:false}
                          ],
                pager: "#plReportGridPage",
                viewrecords: true,
                caption: 'Surveyor Report',
                ignoreCase: true,
                footerrow: true,
            });
            
        }
    });



