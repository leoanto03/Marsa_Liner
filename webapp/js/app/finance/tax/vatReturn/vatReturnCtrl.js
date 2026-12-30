   
'use strict';
     app.controller('vatReturnCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService,$filter,sharedProperties,$state,$q) {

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
                 month : [],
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
         
         
         
         
         $scope.vatReturnPdf = function(){
                        
                 var fromDate = $scope.vatReturn.fromDate;
                 var  toDate = $scope.vatReturn.toDate;
                 
                 var url = 'app/vatreturn/vatReturnPDFExport?fromDate=' + fromDate +'&toDate=' +toDate;
                 
                 var wnd = window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
                 wnd.print();   
             
         }
         
         
         $scope.reset = function(){

             $scope.vatReturn.month=[];
             $scope.vatReturn.fromDate='';
             $scope.vatReturn.toDate='';
             $scope.showReport = false;



         }


         /* ================================================================
          * On-screen view (Search). Read-only: it reuses the two existing
          * endpoints the VAT screen already calls, and does not change them.
          *   app/vatreturn/getVATAmountDetails  -> return summary figures
          *   app/vatreturn/getVatBreakupDetails -> transaction rows per section
          * The Excel export below is untouched.
          * ================================================================ */

         $scope.showReport = false;
         $scope.loading = false;
         $scope.ui = { tab : 'summary', emirate : '' };

         var SECTIONS = [
             { key : 'ABUDHABI', label : 'Abu Dhabi',       grp : 'sr' },
             { key : 'DUBAI',    label : 'Dubai',           grp : 'sr' },
             { key : 'SHARJAH',  label : 'Sharjah',         grp : 'sr' },
             { key : 'AJMAN',    label : 'Ajman',           grp : 'sr' },
             { key : 'UAQ',      label : 'Umm Al Quwain',   grp : 'sr' },
             { key : 'RAK',      label : 'Ras Al Khaimah',  grp : 'sr' },
             { key : 'FUJAIRAH', label : 'Fujairah',        grp : 'sr' },
             { key : 'ZR',       label : 'Zero Rated',      grp : 'zr' },
             { key : 'OS',       label : 'Out of Scope',    grp : 'os' },
             { key : 'SREXP',    label : 'Standard Rated Expenses', grp : 'in' }
         ];

         function num(v) {
             var x = parseFloat(v);
             return isNaN(x) ? 0 : x;
         }

         function longDate(d) {
             if (!d) { return ''; }
             var p = d.split('/');
             var names = [ 'January', 'February', 'March', 'April', 'May', 'June', 'July',
                     'August', 'September', 'October', 'November', 'December' ];
             var name = names[parseInt(p[1], 10) - 1];
             return name ? (p[0] + '-' + name + '-' + p[2]) : d;
         }

         function sumRows(list) {
             var t = { amount : 0, tax : 0, total : 0 };
             angular.forEach(list, function(r) {
                 t.amount += num(r.amount);
                 t.tax    += num(r.tax);
             });
             t.total = t.amount + t.tax;
             return t;
         }

         /* Same payload the Excel export sends: quoted, comma separated months / year. */
         function buildPayload() {
             var p = angular.copy($scope.vatReturn);
             if (p.type == '1') {
                 var months = angular.isArray(p.month) ? p.month : [];
                 if (months.length === 0) {
                     logger.logError("Please select Month");
                     return null;
                 }
                 if (!p.year) {
                     logger.logError("Please select Year");
                     return null;
                 }
                 p.month = months.map(function(m) { return "'" + m + "'"; }).join(',');
                 p.year  = "'" + $scope.vatReturn.year + "'";
             } else {
                 if (!p.fromDate || !p.toDate) {
                     logger.logError("Please select From Date and To Date");
                     return null;
                 }
                 p.month = '';
             }
             return p;
         }

         function buildPeriodLabel() {
             var v = $scope.vatReturn;
             if (v.type == '1') {
                 var names = [];
                 angular.forEach($scope.monthList, function(m) {
                     if (angular.isArray(v.month) && v.month.indexOf(m.id) > -1) {
                         names.push(m.text);
                     }
                 });
                 return names.join(', ') + ' ' + v.year;
             }
             return longDate(v.fromDate) + ' to ' + longDate(v.toDate);
         }

         /* Sales credit notes (DCN, SICN, MACN, MCN, GCN) and purchase credit notes (PCN). */
         $scope.isCreditNote = function(no) {
             return !!no && /(PCN|MCN|DCN|SICN|MACN|GCN)/.test(no);
         };

         $scope.amtClass = function(v) {
             return num(v) < 0 ? 'vr-neg' : '';
         };

         $scope.netVatDue = function() {
             return ($scope.kpi ? $scope.kpi.outputVat - $scope.kpi.inputVat : 0);
         };

         /* Return-summary blocks, same lines and values as the first sheet of the Excel file. */
         function buildSummary(d) {
             function line(no, label, amt, vat, link) {
                 return { no : no, label : label, amt : amt, vat : vat, link : link || null };
             }
             var sr = function(label) { return { tab : 'sr', emirate : label }; };

             return [
                 { title : 'VAT on Sales and all other Outputs', tag : 'Output', vatHead : 'VAT Amount (AED)', rows : [
                     line('1a', 'Standard rated suppliers in Abu Dhabi',          num(d.stdRatedSuppilersAbuDhabiAED),    num(d.stdRatedSuppilersAbuDhabiVatAmount),    sr('Abu Dhabi')),
                     line('1b', 'Standard rated suppliers in Dubai',              num(d.stdRatedSuppilersDubaiAED),       num(d.stdRatedSuppilersDubaiVatAmount),       sr('Dubai')),
                     line('1c', 'Standard rated suppliers in Sharjah',            num(d.stdRatedSuppilersSharjahAED),     num(d.stdRatedSuppilersSharjahVatAmount),     sr('Sharjah')),
                     line('1d', 'Standard rated suppliers in Ajman',              num(d.stdRatedSuppilersAjmanAED),       num(d.stdRatedSuppilersAjmanVatAmount),       sr('Ajman')),
                     line('1e', 'Standard rated suppliers in Umm Al Quwain',      num(d.stdRatedSuppilersUmmAlQuwainAED), num(d.stdRatedSuppilersUmmAlQuwainVatAmount), sr('Umm Al Quwain')),
                     line('1f', 'Standard rated suppliers in Ras Al Khaimah',     0, 0),
                     line('1g', 'Standard rated suppliers in Fujairah',           num(d.stdRatedSuppilersFujairahAED),    num(d.stdRatedSuppilersFujairahVatAmount),    sr('Fujairah')),
                     line('1h', 'Standard rated suppliers - Others',              0, 0),
                     line('2',  'Tax Refunds provided to Tourists under the Tax Refunds for Tourists Scheme', 0, 0),
                     line('3',  'Supplier Subject to the reverse charge provisions', num(d.stdReverseChargeAED), num(d.stdReverseChargeVatAmount)),
                     line('4',  'Zero rated suppliers',                           num(d.stdZeroChargeAED), num(d.stdZeroChargeVatAmount), { tab : 'zr' }),
                     line('5',  'Suppliers of goods and services to customers registered for VAT in other GCC implementing states', num(d.stdOutAED), num(d.stdOutVatAmount), { tab : 'os' }),
                     line('6',  'Exempt suppliers',                               0, 0),
                     line('7',  'Goods Imported into the UAE',                    null, null),
                     line('8',  'Adjustments and additions to goods imported into the UAE', 0, 0),
                     { no : '9', label : 'Totals', amt : num(d.stdAEDamountTotal), vat : num(d.stdVATamountTotal), kind : 'total' }
                 ] },
                 { title : 'VAT on Expenses and all other Inputs', tag : 'Input', vatHead : 'Recoverable VAT Amount (AED)', rows : [
                     line('10', 'Standard rated expenses',                        num(d.stdRatedExpensesAED), num(d.stdRatedExpensesVatAmount), { tab : 'in' }),
                     line('11', 'Suppliers Subject to the reverse charge provisions', num(d.supplierReverseChargeProAED), num(d.supplierReverseChargeProVatAmount)),
                     line('12', 'Amendments/Corrections',                         0, 0),
                     { no : '', label : 'Totals', amt : num(d.stdExpensesAEDTotal), vat : num(d.stdExpensesVATTotal), kind : 'total' }
                 ] },
                 { title : 'Net VAT due', tag : '', vatHead : 'VAT Amount (AED)', rows : [
                     line('13', 'Gross VAT Due',     null, num(d.stdVATamountTotal)),
                     line('14', 'Total Recoverable', null, num(d.stdExpensesVATTotal)),
                     { no : '15', label : 'Net VAT Due', amt : null, vat : num(d.stdVATamountTotal) - num(d.stdExpensesVATTotal), kind : 'net' }
                 ] }
             ];
         }

         function refreshSr() {
             var t = $scope.tabs.sr;
             t.shown = [];
             angular.forEach(t.rows, function(r) {
                 if (!$scope.ui.emirate || r.emirate === $scope.ui.emirate) {
                     t.shown.push(r);
                 }
             });
             t.totals = sumRows(t.shown);
         }

         $scope.setEmirate = function(label) {
             $scope.ui.emirate = label;
             refreshSr();
         };

         /* Click on a summary amount: jump to the tab that lists the rows behind it. */
         $scope.openLink = function(link) {
             if (!link) { return; }
             $scope.ui.tab = link.tab;
             if (link.tab === 'sr') {
                 $scope.setEmirate(link.emirate || '');
             }
         };

         /* Opens the print preview of the underlying voucher, same as the VAT screen. */
         $scope.printVatVoucher = function(voucherNo) {
             if (voucherNo) {
                 utilsService.reportVoucherPrint(voucherNo);
             }
         };

         $scope.view = function() {
             var payload = buildPayload();
             if (!payload) { return; }

             $scope.loading = true;
             $scope.showReport = false;

             var calls = [ $http.post('app/vatreturn/getVATAmountDetails', payload) ];
             angular.forEach(SECTIONS, function(s) {
                 calls.push($http.post('app/vatreturn/getVatBreakupDetails', angular.extend({}, payload, { section : s.key })));
             });

             $q.all(calls).then(function(res) {
                 var d = res[0].data || {};
                 var groups = { sr : [], zr : [], os : [], 'in' : [] };
                 var chips = [];

                 angular.forEach(SECTIONS, function(s, i) {
                     var rows = res[i + 1].data || [];
                     angular.forEach(rows, function(r) { r.emirate = s.label; });
                     groups[s.grp] = groups[s.grp].concat(rows);
                     if (s.grp === 'sr') {
                         chips.push({ label : s.label, count : rows.length });
                     }
                 });

                 $scope.tabs = {
                     sr : { title : 'Standard Rated Supplies - Output', note : 'Sales with standard rated VAT, by emirate.',
                            rows : groups.sr, party : 'Customer / Payer', showEmirate : true, showInvNo : false, empty : 'No standard rated supplies in this period.' },
                     zr : { title : 'Zero Rated Supplies - Output', note : 'Sales charged at 0% VAT.',
                            rows : groups.zr, party : 'Customer / Payer', showEmirate : false, showInvNo : false, empty : 'No zero-rated supplies in this period.' },
                     os : { title : 'Out of Scope - Output', note : 'Supplies to and in other GCC / out of scope.',
                            rows : groups.os, party : 'Customer / Payer', showEmirate : false, showInvNo : false, empty : 'No out-of-scope supplies in this period.' },
                     'in' : { title : 'Standard Rated Expenses - Input', note : 'Purchases with recoverable VAT.',
                            rows : groups['in'], party : 'Supplier', showEmirate : false, showInvNo : true, empty : 'No purchases with input VAT in this period.' }
                 };
                 angular.forEach([ 'zr', 'os', 'in' ], function(k) {
                     $scope.tabs[k].shown  = $scope.tabs[k].rows;
                     $scope.tabs[k].totals = sumRows($scope.tabs[k].rows);
                 });

                 $scope.emirateChips = chips;
                 $scope.ui = { tab : 'summary', emirate : '' };
                 refreshSr();

                 $scope.kpi = { outputVat : num(d.stdVATamountTotal), inputVat : num(d.stdExpensesVATTotal) };
                 $scope.summaryBlocks = buildSummary(d);
                 $scope.periodLabel = buildPeriodLabel();

                 var cn = 0;
                 angular.forEach([ 'sr', 'zr', 'os', 'in' ], function(k) {
                     angular.forEach($scope.tabs[k].rows, function(r) {
                         if ($scope.isCreditNote(r.transactionNo)) { cn++; }
                     });
                 });
                 $scope.creditNoteTotal = cn;

                 $scope.loading = false;
                 $scope.showReport = true;
             }, function() {
                 $scope.loading = false;
                 logger.logError("Failed to load the VAT return. Please try again.");
             });
         };
         
         
         
         
         
         
         $scope.vatReturnExcel = function(){

             var payload = angular.copy($scope.vatReturn);
             if ($scope.vatReturn.type == '1' && angular.isArray($scope.vatReturn.month)) {
                 var selectedMonths = $scope.vatReturn.month;
                 // Build SQL-safe quoted IN clause e.g. '01','02'
                 payload.month = selectedMonths.map(function(m) { return "'" + m + "'"; }).join(',');
                 payload.year  = "'" + $scope.vatReturn.year + "'";
             }else{
            	 payload.month = '';
             }

             $http.post('app/vatreturn/vatReturnExcelExport', payload).success(function(data) {
                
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
                     logger.logSuccess('Excel Export Successfully')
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




