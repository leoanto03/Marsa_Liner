   
'use strict'; 
     app.controller('sstreportCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService,$filter,sharedProperties,$state) {

         $scope.index=[];
         $scope.checked = [];
         var index="";
         $scope.itemsByPage = 150;

         
     var d = new Date();
     var year = d.getFullYear();
     var month = d.getMonth() + 1;
     if (month < 10) {
         month = "0" + month;
     }
     ;
     var day = d.getDate();
     var todayDate = day + "/" + month + "/" + year;
     

         $scope.vatReturn = {
                 
                 type: '1',
                 month : '01',
                 year : '2019',
                 fromDate : todayDate,
                 toDate: todayDate,
             
         }
         
         $http.get('app/vatreturn/getYearList').success(function(datas) {
             debugger;           
             $scope.yearList = datas;    
         }).error(function(datas) {
         });
         
        /* 
         $('#fromDateId').datetimepicker({
             format : 'DD/MM/YYYY',
             pickTime : false
         })
         $('#toDateId').datetimepicker({
             format : 'DD/MM/YYYY',
             pickTime : false
         })
         
         */
         
         
         
//         
//         $('#fromDateId').on("dp.change", function(e) {
//             var from = $('#toDateId').val();
//             var date = from.split("/");
//             from = new Date(date[2], date[1] - 1, date[0]);
//             var to = e.date._d;
//             if (to < from) {
//                 logger.logError("Please Select From Date Less then  To Date");
//                 $('#fromDateId').val('')
//             }
//
//         });
//         
//         $('#toDateId').on("dp.change", function(e) {
//             var from = $('#fromDateId').val();
//             var date = from.split("/");
//             from = new Date(date[2], date[1] - 1, date[0]);
//             var to = e.date._d;
//             if (to < from) {
//                 logger.logError("Please Select To Date Greater then  From Date");
//                 $('#toDateId').val('')
//             }
//
//         });
//         
//         
         
         
         
         
         
         
          $scope.$watch('[vatReturn.fromDate,vatReturn.toDate]', function(newValue) {

              if (newValue != "") {
        
                  if ($scope.vatReturn.fromDate != '' && $scope.vatReturn.toDate != '') {
                      var fromDate = $scope.vatReturn.fromDate;
                      var toDate = $scope.vatReturn.toDate;
                      fromDate = fromDate.split("/");
                      fromDate = new Date(fromDate[2], fromDate[1], fromDate[0]);
                      toDate = toDate.split("/");
                      toDate = new Date(toDate[2], toDate[1], toDate[0]);
                      if (fromDate <= toDate) {

                      } else {
                          $scope.vatReturn.toDate = '';
                          logger.logError("To Date Should be greater than From Date");
                      }
                  }
              }
          });
         
         $scope.typeList=[];
         var types={};
         types.id='1';
         types.text='By Month';
         $scope.typeList.push(types);
         
         var types={};
         types.id='2';
         types.text='By Date';
         $scope.typeList.push(types);
         
         
         
         $scope.monthList=[];
         debugger;
         var month={};
         month.id='01';
         month.text='January';
         $scope.monthList.push(month);
         
         month={};
         month.id='02';
         month.text='February';
         $scope.monthList.push(month);
         
         month={};
         month.id='03';
         month.text='March';
         $scope.monthList.push(month);
         
         month={};
         month.id='04';
         month.text='April';
         $scope.monthList.push(month);
         
         month={};
         month.id='05';
         month.text='May';
         $scope.monthList.push(month);
         
         month={};
         month.id='06';
         month.text='June';
         $scope.monthList.push(month);
         
         month={};
         month.id='07';
         month.text='July';
         $scope.monthList.push(month);
         
         month={};
         month.id='08';
         month.text='August';
         $scope.monthList.push(month);
         
         month={};
         month.id='09';
         month.text='September';
         $scope.monthList.push(month);
         
         month={};
         month.id='10';
         month.text='October';
         $scope.monthList.push(month);
         
         month={};
         month.id='11';
         month.text='November';
         $scope.monthList.push(month);
         
         month={};
         month.id='12';
         month.text='December';
         $scope.monthList.push(month);
         
         
         $scope.companyList=[];
         var types={};
         types.id='C0029';
         types.text='C0029-MARSALINER-MALAYSIA';
         $scope.companyList.push(types);
         
         var types={};
         types.id='C0033';
         types.text='C0033-MALYASIA AGENCY';
         $scope.companyList.push(types);
         
         $scope.vatReturnPdf = function(){
                        
                 var fromDate = $scope.vatReturn.fromDate;
                 var  toDate = $scope.vatReturn.toDate;
                 
                 var url = 'app/vatreturn/vatReturnPDFExport?fromDate=' + fromDate +'&toDate=' +toDate;
                 
                 var wnd = window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
                 wnd.print();   
             
         }
         
         
         $scope.reset = function(){
             
             $scope.vatReturn.month='';
             $scope.vatReturn.fromDate='';
             $scope.vatReturn.toDate='';

             
             
         }
         
         
         
         
         
         
         $scope.vatReturnExcel = function(){
             
             
             $http.post('app/vatreturn/sstReportExcelExport',$scope.vatReturn).success(function(data) {
                
                 if(data.success==true){
                     
                     $scope.fileUrl = data.filePath;    
                     
                     $scope.downloadFilePath = data.filePath.split("/");
                     $scope.actualLength=$scope.downloadFilePath.length;
                     $scope.fileLength=$scope.actualLength - 1;
                     $scope.downloadFile = $scope.downloadFilePath[$scope.fileLength];
                     console.log($scope.downloadFile)
                     
                      $('#vatExcel').attr('href','filePath/'+$scope.downloadFile);
                     $("#vatExcel").bind('click', function() {
                    });
                    $('#vatExcel').simulateClick('click');
                     log.Success('Excel Export Successfully')
                 }
             });
             
         }
         
         
         
         
         $.fn.simulateClick = function() {
             return this.each(function() {
                 if ('createEvent' in document) {
                     var doc = this.ownerDocument, evt = doc
                             .createEvent('MouseEvents');
                     evt.initMouseEvent('click', true, true, doc.defaultView, 1, 0,
                             0, 0, 0, false, false, false, false, 0, null);
                     this.dispatchEvent(evt);
                 } else {
                     this.click(); // IE
                 }
             });
         }
         
         
         
    });




