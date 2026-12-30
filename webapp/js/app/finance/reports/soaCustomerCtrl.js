
app.controller('soaCustomerCtrl', function($scope, $rootScope,
            $http, logger, $log, ngDialog, $modal, $window,$location,$filter,utilsService) {

    $scope.objSoa={
            company :'',
            mlo : '',
            fromDate :'',
            toDate :'',
            payerCode:'',
            mloCode : '',
            soacheck:false,
            soaviewcheck:false,
            soaexpcheck:false,
            soaexccheck:false,
            soaexagecheck:false,
            soaextradecheck:false
            
    }
    
    $scope.companyList = [];
    $("#txtCompanyCode").multiselect({
        maxHeight: 200,   
        includeSelectAllOption: true,
        disableIfEmpty: true,
        enableCaseInsensitiveFiltering: true,
        onDropdownHide: function (event) {
            
        }
      });
    
    $scope.getList = function(){
        var url = "app/receivable/soaCustomerList"
            $http.get(url).success(function(data){
                console.log(data)
                if (data.success == true){
                    $scope.customerList = data.soaCustomerList[0];
                    $scope.mloList = data.soaCustomerList[1];
                    $('#company_select').selectivity({
                        allowClear: true,
                        items:data.soaCustomerList[0],
                        placeholder: ''
                    }); 
                    $('#mlo_select').selectivity({
                        allowClear: true,
                        items:data.soaCustomerList[1],
                        placeholder: ''
                    }); 
                } 
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
            
    };
    $scope.getList();
    
    
    
    $('#company_select').on('selectivity-selected',function(obj){
        $scope.objSoa.company= obj.item.id;
    });
    $('#mlo_select').on('selectivity-selected',function(obj){
        $scope.objSoa.mlo= obj.item.id;
    });
    
    $scope.datepicker = function() {
                $scope.disabled = function(date, mode) {
                    return (mode === 'day' && (date.getDay() === 0 || date.getDay() === 6));
                };
    
                $scope.dattaxdata.colorseOptions = {
                    formatYear : 'yy',
                    startingDay : 1
                };
    
                $scope.formats = [ 'dd-MM-yyyy' ];
                $scope.format = $scope.formats[0];
            }
    
            $scope.opentime = function($event,value) {
                $event.preventDefault();
                $event.stopPropagation();
    
                $scope[value] = true;
            };
       $scope.reset = function(){
           $('.fa-remove').click();
           $scope.objSoa={company :'',mlo : '',fromDate :'',toDate :''};
       }     
     
       $scope.exportData =function(obj){
           var msg="";
           var warningStatus=false;
               if(obj.company == ''){
                   msg="<li>Company !.</li>";
                   warningStatus=true;
               }
               if(obj.mlo == ''){
                   msg+="<li>Mlo !.</li>";
                   warningStatus=true;
               }
               if(obj.fromDate == ''){
                   msg+="<li>From Date !.</li>";
                   warningStatus=true;
               }
               if(obj.toDate == '') {
                   msg+="<li>To Date !</li>";
                   warningStatus=true;
               }
                 //Save Method
               if(warningStatus){
                 "</ul>"
                 logger.logError("\n"+msg);
                 s1="";
                 warningStatus=false;
               }
        else{
           var url = 'app/receivable/excelExport';
           $http({
               url:url,
               method: "post",
               data: obj
               }).success(function(data) {
               $("#tbPdfExport").bind('click', function () {
                   //  alert('clicked');
                     
                  });
                 $('#tbPdfExport').simulateClick('click');
           });
       }
       $.fn.simulateClick = function() {
           return this.each(function() {
       if('createEvent' in document) {
           var doc = this.ownerDocument,
               evt = doc.createEvent('MouseEvents');
           evt.initMouseEvent('click', true, true, doc.defaultView, 1, 0, 0, 0, 0, false, false, false, false, 0, null);
           this.dispatchEvent(evt);
       } else {
           this.click(); // IE
       }
       });
       }
      }
       var s1="";
       $scope.getProfitLossGrid = function(profitandLosssearch,profitLossData) {
           $scope.submitted=true;
           "<ul>"
             if(profitandLosssearch.company.$invalid){
               s1="<li>Company !.</li>"; 
              
           } if(profitandLosssearch.validfromDate.$invalid){
               s1+="<li>From Date!.</li>";
              
           } if(profitandLosssearch.validtoDate.$invalid ){
               s1+="<li>To Date!</li>";
           } if(profitandLosssearch.$invalid){
               //Save Method
               "</ul>"
               logger.logError("\n"+s1);
               s1="";
           }else if(profitandLosssearch.$valid){
               //Save Method
               $location.path("/reports/finance/profitandlossSearch/profitLossReport");
               $scope.viewProfitAndlossAccount(profitLossData);
           }
       };
       
 });





app.controller('soaCustomerController', function($scope, $rootScope,
            $http, logger, $log, ngDialog, $modal, $window,$location,$filter, $timeout,validationService,toaster,utilsService) {
    $scope.soa={
            companyCode :'',
            currency :'USD',
            usercomp   :'',
            payerCode : '',
            filterPayerCode:'',
            fromDate :'',
            toDate :'',
            paymentCode:'',
            isInvoiceAmount:false,
            bulkInvoice:[],
            isCustomer : '',
            companyCodes:'',
            payergroupcode:'',
            soacheck:false,
            vesselId : '',
            voyageNo : '',
            pol : ''
    }

    // ════════════════════════════════════════════════════════════════════
    // PAYER SOA POPUP — reuses receivable agewise endpoints
    // ════════════════════════════════════════════════════════════════════
    // -- Currency toggle (USD / AED) for View Report grid + detail subgrids --
    $scope.onSoaCurrencyChange = function () {
        var aed = ($scope.soa.currency === 'AED');
        // TOTAL Amt / Current balance swap USD<->AED on these grids (TC Amount stays in its own currency)
        function toggle(gridId) {
            var g = $("#" + gridId);
            if (!g.length || !g[0].grid) return;
            if (aed) { g.jqGrid('showCol', 'balanceAmountAed'); g.jqGrid('hideCol', 'balanceAmount'); }
            else     { g.jqGrid('showCol', 'balanceAmount');    g.jqGrid('hideCol', 'balanceAmountAed'); }
            // hideCol/showCol collapses the autowidth stretch — refill the container width
            var w = g.closest('.ui-jqgrid').parent().width();
            if (w) { g.jqGrid('setGridWidth', w, true); }
        }
        toggle('soaCustomerGrid');         // View Report (Current balance)
        toggle('soaConsolidatedGrid');     // View Consolidated (TOTAL Amt)
        toggle('soaConsolidatedGridinv');  // View Consolidated - invoice amount variant
        // collapse any open View Report subgrids so they re-render in the selected currency
        var mg = $("#soaCustomerGrid");
        if (mg.length && mg[0].grid) { mg.trigger("reloadGrid"); }
    };
    
        $scope.openPayerBreakup = function(payerCode, payerName) {
        var asOnDate = $scope.soa.toDate || '';
        if (asOnDate && asOnDate.indexOf('-') > -1) {
            var parts = asOnDate.split('-');
            asOnDate = parts[0] + '/' + parts[1] + '/' + parts[2];
        }

        var payload = {
            companyCode   : ($scope.soa.companyCode || ($scope.soa.companyCodes && ($scope.soa.companyCodes[0] || $scope.soa.companyCodes)) || 'C0001'),
            payerCode     : payerCode,
            fromDate      : asOnDate,
            paymentCenter : ''
        };

        $http.post('app/arAgewise/getPayerSoaBreakup', payload).success(function(data) {
            if (data.success) {
                $scope.breakupPayerCode     = payerCode;
                $scope.breakupPayerNameOnly = payerName;
                $scope.breakupPayerName     = payerCode + ' - ' + payerName;
                $scope.breakupAsOnDate      = asOnDate;

                var soaList = data.payerSoaList || [];
                var asOnParts = asOnDate.split('/');
                var asOnObj   = new Date(asOnParts[2], asOnParts[1] - 1, asOnParts[0]);
                soaList.forEach(function(row) {
                    row.jobNo = '';
                    if (row.invoiceDate) {
                        var dp  = row.invoiceDate.split('-');
                        var inv = new Date(dp[2], dp[1] - 1, dp[0]);
                        var diff = Math.floor((asOnObj - inv) / 86400000);
                        row.ageingDays = diff > 0 ? diff : 0;
                    } else {
                        row.ageingDays = 0;
                    }
                });

                var gIdx = 0, groupSizes = {};
                soaList.forEach(function(row) {
                    var isNew = row.receiptVoucherNo || (!row.receiptVoucherNo && !row.receiptAmt);
                    if (isNew) gIdx++;
                    row.groupIndex = gIdx;
                    groupSizes[gIdx] = (groupSizes[gIdx] || 0) + 1;
                });
                soaList.forEach(function(row) { row.groupCount = groupSizes[row.groupIndex] || 1; });

                $scope.payerBreakupList = soaList;
                $scope.payerAgeingList  = data.ageingList;

                $scope.payerBreakupModal = $modal.open({
                    templateUrl : 'payerBreakupModal',
                    scope       : $scope,
                    size        : 'lg',
                    windowClass : 'modal-xl',
                    backdrop    : 'static'
                });
            } else {
                logger.logError("No Records Found for this Payer!");
            }
        }).error(function() {
            logger.logError("Error loading Payer SOA. Please try again.");
        });
    };

    $scope.closeBreakupModal = function() {
        if ($scope.payerBreakupModal) { $scope.payerBreakupModal.close(); }
    };

    $scope.exportPayerSoaBreakup = function() {
        var payload = {
            companyCode   : ($scope.soa.companyCode || ($scope.soa.companyCodes && ($scope.soa.companyCodes[0] || $scope.soa.companyCodes)) || 'C0001'),
            payerCode     : $scope.breakupPayerCode,
            payerName     : $scope.breakupPayerNameOnly,
            fromDate      : $scope.breakupAsOnDate,
            paymentCenter : ''
        };
        $http.post('app/arAgewise/exportPayerSoaBreakup', payload).success(function(data) {
            if (data.success) {
                var link = document.getElementById('PayerSOAExport');
                link.href = 'filePath/PayerSOA.xls';
                link.click();
            } else {
                logger.logError("Export Failed. Please Try Again!");
            }
        }).error(function() {
            logger.logError("Export Error. Please Try Again!");
        });
    };
    
    $('#soaFromDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime: false
    });
    $('#soaToDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime: false
    });

    // To Date defaults to today (dd/mm/yyyy); the user can still change it
    $scope.setDefaultToDate = function(){
        var d = new Date();
        var today = ('0' + d.getDate()).slice(-2) + '/' + ('0' + (d.getMonth() + 1)).slice(-2) + '/' + d.getFullYear();
        $scope.soa.toDate = today;
        $('#txtToDate').val(today);
    };
    $scope.setDefaultToDate();

    
    $scope.getDropdownvalue = function() {
        var url = 'voyageCosting/vessel?formCode=' + $('#form_code_id').val();

        $http.get(url).success(function(data) {
            $scope.vesselList = data.vesselList;
        });
    };
       
    $scope.$watch('soa.vesselId', function(newValue, oldValue) {

        $scope.soa.voyageNo = '';
        $scope.voyageList = [];

        if(newValue != ''){
            $scope.onChangeVesselNew(newValue);
        }
    });
       
    $scope.onChangeVesselNew = function(vesselId) {

        $http.get('app/commonUtility/voyageList?vesselCode=' + vesselId)
        .success(function(data) {

            $scope.voyageList = data;

            $('#voyageNo').on('selectivity-selected', function(obj){
                $scope.soa.voyageNo = obj.item.id;
            });

        });

    };
    
    $scope.$watch('soa.voyageNo', function(newValue, oldValue) {

        $scope.soa.pol = '';
        $scope.voyagePolList = [];

        if (newValue != '') {
            $scope.getPolList(newValue);
        }

    });
    
    $scope.getPolList = function(voyageNo) {

    	$http.get('app/commonUtility/getPortByVoyageISO?voyageId=' + voyageNo)
        .success(function(data) {

            $scope.voyagePolList = data.portList;

        });

    };
       $scope.getDropdownvalue();  
    
    $scope.isConsolidated =false;
    $scope.agentviewonly = false;

    // User Type: AGENT / PRINCIPAL / BOTH.
    //   Agent logins (employee_master.sa_right='Y'): the single option Agent, locked to themselves; the
    //     server ignores anything sent and uses the login.
    //   Everyone else (principal finance users): all three. BOTH = everything (the existing report),
    //     PRINCIPAL = documents not created by an agent, AGENT = documents created by the chosen agent
    //     (or by any agent when "All Agents" is left).
    //   The Agent Group is sent as its id; the server turns it into the group's members.
    $scope.agentUi = { userType: 'BOTH', canSwitch: false, canEditGroups: false, ownName: '', group: '',
                       groups: [], agents: [], options: [], show: true };
    $scope.syncAgentCode = function(){
        var ui = $scope.agentUi;
        $scope.soa.userType   = ui.canSwitch ? ui.userType : '';
        $scope.soa.agentGroup = (ui.canSwitch && ui.userType === 'AGENT') ? ui.group : '';
    };
    $scope.onUserTypeChange = function(){
        if($scope.agentUi.userType !== 'AGENT'){
            $scope.agentUi.group = '';
        }
        $scope.syncAgentCode();
    };
    // Names under the Agent Group drop-down: the members of the chosen group; for an agent login, themselves.
    $scope.agentMembersLabel = function(){
        var ui = $scope.agentUi;
        if(!ui.canSwitch){ return ui.ownName ? 'Showing: ' + ui.ownName : ''; }
        if(!ui.group){ return 'All agents'; }
        for(var i = 0; i < ui.groups.length; i++){
            if(ui.groups[i].id === ui.group){
                return ui.groups[i].members.map(function(m){ return m.text; }).join(', ');
            }
        }
        return '';
    };
    // ── Agent Group manager (principal finance users): create / delete a group, add / remove a member ──
    $scope.agentMgr = { group: '', newName: '', addEmp: '' };
    $scope.openAgentGroupManager = function(){
        $scope.agentMgr.group = $scope.agentUi.groups.length ? $scope.agentUi.groups[0].id : '';
        $scope.agentMgr.newName = '';
        $scope.agentMgr.addEmp = '';
        $scope.agentMgrModal = $modal.open({
            templateUrl : 'soaAgentGroupModal',
            scope       : $scope,
            backdrop    : 'static'
        });
    };
    $scope.closeAgentGroupManager = function(){
        if($scope.agentMgrModal){ $scope.agentMgrModal.close(); }
    };
    $scope.agentMgrSelected = function(){
        var gs = $scope.agentUi.groups;
        for(var i = 0; i < gs.length; i++){
            if(gs[i].id === $scope.agentMgr.group){ return gs[i]; }
        }
        return null;
    };
    $scope.agentMgrMembers = function(){
        var g = $scope.agentMgrSelected();
        return g ? g.members : [];
    };
    // active agents that are not in the selected group yet
    $scope.agentMgrCandidates = function(){
        var inGroup = {};
        $scope.agentMgrMembers().forEach(function(m){ inGroup[m.id] = true; });
        return $scope.agentUi.agents.filter(function(a){ return !inGroup[a.id]; });
    };
    $scope.agentMgrCall = function(body, okMessage){
        $http.post('app/receivable/updateSoaAgentGroup', body).success(function(r){
            if(!r.success){
                logger.logError(r.message || "Could not save the agent group");
                return;
            }
            $scope.agentUi.groups = r.agentGroups || [];
            // keep both drop-downs pointing at a group that still exists
            var ids = $scope.agentUi.groups.map(function(g){ return g.id; });
            if(ids.indexOf($scope.agentMgr.group) < 0){ $scope.agentMgr.group = ids.length ? ids[0] : ''; }
            if($scope.agentUi.group && ids.indexOf($scope.agentUi.group) < 0){ $scope.agentUi.group = ''; }
            $scope.agentMgr.addEmp = '';
            $scope.syncAgentCode();
            logger.logSuccess(okMessage);
        }).error(function(){
            logger.logError("Error Please Try Again");
        });
    };
    $scope.agentMgrAddGroup = function(){
        var name = ($scope.agentMgr.newName || '').trim();
        if(!name){ logger.logError("Enter a group name"); return; }
        $scope.agentMgrCall({ action: 'ADD_GROUP', groupName: name }, "Group added");
        $scope.agentMgr.newName = '';
    };
    $scope.agentMgrDeleteGroup = function(){
        var g = $scope.agentMgrSelected();
        if(!g){ return; }
        if(!$window.confirm("Delete the group '" + g.text + "'? Its members stay as agents; only the group goes.")){ return; }
        $scope.agentMgrCall({ action: 'DELETE_GROUP', groupId: g.id }, "Group deleted");
    };
    $scope.agentMgrAddMember = function(){
        if(!$scope.agentMgr.group || !$scope.agentMgr.addEmp){ return; }
        $scope.agentMgrCall({ action: 'ADD_MEMBER', groupId: $scope.agentMgr.group, empId: $scope.agentMgr.addEmp }, "Agent added to the group");
    };
    $scope.agentMgrRemoveMember = function(m){
        $scope.agentMgrCall({ action: 'REMOVE_MEMBER', groupId: $scope.agentMgr.group, empId: m.id }, "Agent removed from the group");
    };

    // Native form reset puts the checkbox/select DOM back to their defaults without touching the
    // model, so redraw them from the model.
    $scope.formreset = function(){
        $scope.agentUi.show = false;
        $timeout(function(){ $scope.agentUi.show = true; $scope.setDefaultToDate(); });
    };
    $http.get('app/receivable/getSoaAgentContext').success(function(ctx){
        $scope.agentUi.canSwitch = !!ctx.canSwitch;
        $scope.agentUi.canEditGroups = !!ctx.canEditGroups;
        $scope.agentUi.options = ctx.userTypeOptions || [];
        $scope.agentUi.userType = ctx.userType;
        $scope.agentUi.groups = ctx.agentGroups || [];
        $scope.agentUi.agents = ctx.agentList || [];
        $scope.agentUi.group = ctx.agent ? ctx.agentGroup : '';
        if(ctx.agent){
            // the member list of the agent's own group holds their name
            var me = null;
            ($scope.agentUi.groups[0] ? $scope.agentUi.groups[0].members : []).forEach(function(m){ if(m.id === ctx.agentCode){ me = m.text; } });
            $scope.agentUi.ownName = me || ctx.agentCode;
        }
        $scope.syncAgentCode();
    }).error(function(){
        logger.logError("Error loading user type");
    });

    $http.post('app/dashboard/getUserObj').success(function(comdatas){
        debugger;
        if(comdatas.agent){
            $scope.agentviewonly = true;
        }
        else{
            $scope.agentviewonly = false;
        }
        $scope.soa.companyCode=comdatas.companyCode;
        $scope.soa.usercomp=comdatas.companyCode;
    }).error(function(datas){
        logger.logError("Error");
    });
    
    $scope.getList = function(){

        $scope.CategoryList =[];
        var data ={
                'id':'paymentCentre',
                'text':'Payment centre wise'
        };
        
        $scope.CategoryList.push(data);
        var data1 ={
                'id':'company',
                'text':'Company Wise'
        };
       
        $scope.CategoryList.push(data1);
       
     /*   debugger;
        console.log("soa " + $('#form_code_id').val())
        $http.get('app/usermaster/getCompanyList?formCode='+$('#form_code_id').val()).success(function(data) {
            $scope.companyList = data;
            console.log($scope.companyList);
        }).error(function(data) {
        });
        */
        
        $("#txtCompanyCode").multiselect({
            maxHeight: 200,   
            includeSelectAllOption: true,
            disableIfEmpty: true,
            enableCaseInsensitiveFiltering: true,
            onDropdownHide: function (event) {
                
            }
          });
        $('#txtCompanyCode').multiselect('deselectAll', false);
        $('#txtCompanyCode').multiselect('updateButtonText');
        $("#txtCompanyCode").multiselect('rebuild');
        console.log($('#form_code_id').val());
       /* $http.get('app/usermaster/getCompanyList?formCode='+$('#form_code_id').val()).success(function(datas) {
            debugger;           
            $scope.companyList = datas;    
            $timeout(function() {
                $('#txtCompanyCode').multiselect('deselectAll', false);
                $('#txtCompanyCode').multiselect('updateButtonText');
                $("#txtCompanyCode").multiselect('rebuild');
            
            }, 2, false);
            $("#multiselect-button").addClass("width_100 input-sm line-height-5");
            }).error(function(datas) {
        });*/
        
        $http.get('app/usermaster/getCompanyList?formCode=' + $('#form_code_id').val())
        .success(function(datas) {
            $scope.companyList = datas;

            if ($scope.companyList && $scope.companyList.length > 0) {
                $scope.soa.companyCodes = [$scope.companyList[0].id];
            }

            $timeout(function() {
                $("#txtCompanyCode").multiselect({
                    maxHeight: 200,
                    includeSelectAllOption: true,
                    disableIfEmpty: true,
                    enableCaseInsensitiveFiltering: true
                });

                // Pre-select the first item in the plugin UI
                if ($scope.companyList && $scope.companyList.length > 0) {
                    $('#txtCompanyCode').multiselect('select', $scope.companyList[0].id);
                }

                $('#txtCompanyCode').multiselect('rebuild');

            }, 200); // increased to 200ms to let ng-options finish rendering

        }).error(function() {
            logger.logError("Error loading company list");
        });
        
        $http.get('app/receivable/getPaymentCentreList').success(function(data) {
            $scope.paymentList = data;
        }).error(function(data) {
        });
        
        $http.get('app/commonUtility/getSubAccountCodeListTradeDebtorsCR').success(function(datas) {
            $scope.payerList = [];
            $scope.payerList = datas;
            }).error(function(datas) {
        }); 
        
        $http.get('app/commonUtility/getPayerGroup').success(function(datas) {
            $scope.payerGroupList = [];
            $scope.payerGroupList = datas;
            }).error(function(datas) {
        }); 
    
    };
    
    $scope.getList();
    
    $scope.$watch('soa.isCustomer', function(newValue, oldValue) {
        $scope.customerList = [];
        if (newValue == true) {
            $http.get('app/corgCustomerWise/getCustomerList').success(function(datas) {
                $scope.customerList = datas.mloList;
                }).error(function(datas) {
            }); 
        }
    });
    
    $scope.$watch('soa.customerCode', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $scope.payerList = [];
            $http.post('app/corgCustomerWise/getPayerForCustomer', newValue).success(function(datas) {
                $scope.payerList = datas.payerList;
                }).error(function(datas) {
            });
        }else{
            $http.get('app/commonUtility/getSubAccountCodeListTradeDebtorsCR').success(function(datas) {
                $scope.payerList = [];
                $scope.payerList = datas;
                }).error(function(datas) {
            }); 
        }
    });
    
    $scope.categoryType ='company';
    $scope.isPayementCentre =false; 
    $scope.isPayerselected=false;
    $scope.$watch('categoryType', function(newValue, oldValue) {
        debugger;
        if(newValue.id =='paymentCentre'){
           $scope.soa.companyCode = '';
           $scope.isPayementCentre =true; 
        }if(newValue.id =='company'){
            $scope.soa.paymentCode = '';
            $scope.isPayementCentre =false; 
         }
    });
    
    
    $scope.objsoa={
            payerCode:$scope.soa.payerCode,
            invoiceType:'',
            bulkInvoice:[],
            invoices:''
    }
    
    $scope.invoiceTypeList =[];
    
    var data4 ={
            'id':'Sel',
            'text':'Select'
    };
    
    $scope.invoiceTypeList.push(data4);
    
    var data ={
            'id':'GI',
            'text':'General Invoice'
    };
    
    $scope.invoiceTypeList.push(data);
    
    var data1 ={
            'id':'SI',
            'text':'Freight Invoice'
    };
    $scope.invoiceTypeList.push(data1);
    
    var data2 ={
            'id':'PHC',
            'text':'PHC Invoice'
    };

    $scope.invoiceTypeList.push(data2);
    
    var data3 ={
            'id':'CN',
            'text':'Credit Note'
    };

    $scope.invoiceTypeList.push(data3);
    
    var data4 ={
            'id':'DN',
            'text':'Debit Note'
    };

    $scope.invoiceTypeList.push(data4);
    
    var data5 ={
            'id':'SF',
            'text':'Safeen Invoice'
    };

    $scope.invoiceTypeList.push(data5);
    
     var data6 ={
            'id':'SIN',
            'text':'Singapore Safeen Invoice'
    };

    $scope.invoiceTypeList.push(data6);
    
    var data7 ={
            'id':'SFPH',
            'text':'Safeen PHC Invoice'
    };

    $scope.invoiceTypeList.push(data7);
    
    $scope.$watch('objsoa.invoiceType', function(newValue, oldValue) {
        $scope.invoiceList=[];
        if(newValue == 'GI')
        {
            angular.forEach($scope.outStandingList, function (row,index) {
                debugger;
                if(row.transactionNo.indexOf(newValue) > -1)
                {
                    var obj={
                            'id':row.transactionNo,
                            'text':row.transactionNo
                    }
                    $scope.invoiceList.push(obj);
                }
            });
            console.log($scope.invoiceList);
        }
        else if(newValue == 'SI')
        {
            angular.forEach($scope.outStandingList, function (row,index) {
                debugger;
                if(row.transactionNo.indexOf('IN') > -1)
                {
                    var obj={
                            'id':row.transactionNo,
                            'text':row.transactionNo
                    }
                    $scope.invoiceList.push(obj);
                }
            });
            console.log($scope.invoiceList);
        }
        else if(newValue == 'PHC')
        {
            angular.forEach($scope.outStandingList, function (row,index) {
                debugger;
                if(row.transactionNo.indexOf(newValue) > -1)
                {
                    var obj={
                            'id':row.transactionNo,
                            'text':row.transactionNo
                    }
                    $scope.invoiceList.push(obj);
                }
            });
            console.log($scope.invoiceList);
        }
        else if(newValue == 'CN')
        {
            angular.forEach($scope.outStandingList, function (row,index) {
                debugger;
                if(row.transactionNo.indexOf(newValue) > -1)
                {
                    var obj={
                            'id':row.transactionNo,
                            'text':row.transactionNo
                    }
                    $scope.invoiceList.push(obj);
                }
            });
            console.log($scope.invoiceList);
        }
        else if(newValue == 'DN')
        {
            angular.forEach($scope.outStandingList, function (row,index) {
                debugger;
                if(row.transactionNo.indexOf(newValue) > -1)
                {
                    var obj={
                            'id':row.transactionNo,
                            'text':row.transactionNo
                    }
                    $scope.invoiceList.push(obj);
                }
            });
            console.log($scope.invoiceList);
        }else if(newValue == 'SF'){
            angular.forEach($scope.outStandingList, function (row,index) {
                debugger;
                if(row.transactionNo.indexOf(newValue) > -1)
                {
                    var obj={
                            'id':row.transactionNo,
                            'text':row.transactionNo
                    }
                    $scope.invoiceList.push(obj);
                }
            });
            console.log($scope.invoiceList);
        }else if(newValue == 'SIN'){
            angular.forEach($scope.outStandingList, function (row,index) {
                debugger;
                if(row.transactionNo.indexOf(newValue) > -1)
                {
                    var obj={
                            'id':row.transactionNo,
                            'text':row.transactionNo
                    }
                    $scope.invoiceList.push(obj);
                }
            });
            console.log($scope.invoiceList);
        }else if(newValue == 'SFPH'){
            angular.forEach($scope.outStandingList, function (row,index) {
                debugger;
                if(row.transactionNo.indexOf(newValue) > -1)
                {
                    var obj={
                            'id':row.transactionNo,
                            'text':row.transactionNo
                    }
                    $scope.invoiceList.push(obj);
                }
            });
            console.log($scope.invoiceList);
        }
        
        
        $timeout(function() { 
            
            $("#txtInvoice").multiselect({
                maxHeight: 400,
                includeSelectAllOption: true,
                selectAllText: 'Select All',
                enableFiltering: true,
                enableCaseInsensitiveFiltering: true,
                filterPlaceholder: 'Search',
                onChange: function(element, checked) {
                    debugger;
                 
                  
                }
              });
            
            $("#multiselect-button").addClass("width_75 input-sm line-height-5");
            
            
            
            }, 2, false);
        
        $timeout(function() {
            $('#txtInvoice').multiselect('deselectAll', false);
            $('#txtInvoice').multiselect('updateButtonText');
            $("#txtInvoice").multiselect('rebuild');
        
        }, 2, false);
       
    });
    
    $scope.isBulkMail=false;
    $scope.ViewBulkMailDiv=function(trialBalanceForm){
        $scope.objsoa.invoiceType='Sel';
      //  if (new validationService().checkFormValidity(trialBalanceForm)) {
                if($scope.soa.payerCode != ''){
                    if(!$scope.isBulkMail){
                        $scope.viewsoaConsolidated();
                        $scope.isBulkMail=true;
                        $scope.isPayerselected=true;
                        $scope.invoiceList=[];

                        $timeout(function() { 
                            
                            $("#txtInvoice").multiselect({
                                maxHeight: 400,
                                includeSelectAllOption: true,
                                selectAllText: 'Select All',
                                enableFiltering: true,
                                enableCaseInsensitiveFiltering: true,
                                filterPlaceholder: 'Search',
                               
                              });
                            
                            $("#multiselect-button").addClass("width_75 input-sm line-height-5");
                            
                            
                            
                            }, 2, false);
                            
                    }
                    else{
                        $scope.isBulkMail=false;
                    }
                }else{
                    $scope.soa.payerCode = '';
                    logger.logError("Please select Payer!..");
                }
            
        /*}else {
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew(trialBalanceForm.$validationSummary), 555000, 'trustedHtml');
        }*/
    }

    $scope.bulkPrint=function(){
        
        var invoice = "";
        if($scope.objsoa.bulkInvoice.length>0){
            var invoice = '';
            angular.forEach($scope.objsoa.bulkInvoice, function (item, key) {
                debugger;
                if($scope.objsoa.bulkInvoice.length>0){
                    debugger;
                    if($scope.objsoa.bulkInvoice[key]!=undefined){
                        if(invoice==""){
                            invoice = item.id;
                        }else{
                            invoice +=","+ item.id;
                        }       
                        $scope.objsoa.invoices = invoice;
                    }                             
                }                              
            });
            debugger;
            console.log($scope.objsoa);
        }else{
            $scope.objsoa.invoices = '';
        }
        
        if($scope.objsoa.invoiceType=='PHC'){
            var url = 'app/PHCInvoice/bulkPrint?phcInvoiceNos='+$scope.objsoa.invoices;
            var wnd = window.open(url, 'Simatech', 'height=400,width=750,top=100,left=100,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
            wnd.print();    
        }else if($scope.objsoa.invoiceType=='SI'){
            var url = 'app/invoice/bulkPrint?invoiceno=' + $scope.objsoa.invoices + '&selectedDropDown=both';
            var wnd = window.open(url, 'Simatech', 'height=400,width=750,top=100,left=100,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
            wnd.print();
        }else if($scope.objsoa.invoiceType=='GI'){
            var url = 'app/generalinvoice/bulkPrint?invoiceNos='+$scope.objsoa.invoices;
            var wnd = window.open(url, 'Simatech', 'height=400,width=750,top=100,left=100,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
            wnd.print();
        }else if($scope.objsoa.invoiceType=='CN'){
            var url = 'app/creditNote/bulkPrint?creditNoteCodes='+$scope.objsoa.invoices;
            var wnd = window.open(url, 'Simatech', 'height=400,width=750,top=100,left=100,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
            wnd.print();
        }else if($scope.objsoa.invoiceType=='DN'){
            var url = 'app/debitnote/bulkPrint?creditNoteCodes='+$scope.objsoa.invoices;
            var wnd = window.open(url, 'Simatech', 'height=400,width=750,top=100,left=100,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
            wnd.print();
        }else if($scope.objsoa.invoiceType=='SF'){
            var url = 'app/safeenInvoice/print?invoiceno=' + $scope.objsoa.invoices + '&selectedDropDown=both';
            var wnd = window.open(url, 'Simatech', 'height=400,width=750,top=100,left=100,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
            wnd.print();
        }else if($scope.objsoa.invoiceType=='SIN'){
            var url = 'app/safeenInvoice/printSIN?invoiceno=' + $scope.objsoa.invoices + '&selectedDropDown=both';
            var wnd = window.open(url, 'Simatech', 'height=400,width=750,top=100,left=100,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
            wnd.print();
        }else if($scope.objsoa.invoiceType=='SFPH'){
            var url = 'app/SafeenPHCInvoice/print?phcInvoiceNo=' + $scope.objsoa.invoices + '&selectedPrintOption=both';
            var wnd = window.open(url, 'Simatech', 'height=400,width=750,top=100,left=100,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
            wnd.print();
        }
        
    }
    
    $scope.sendSOA=function(trialBalanceForm){
        $scope.soa.companyCode='';
        if($scope.soa.companyCodes.length>0){
            $scope.soa.companyCode=$scope.soa.companyCodes[0];
        }
        console.log($scope.soa.companyCode);
        
        //if (new validationService().checkFormValidity(trialBalanceForm)) {
        if($scope.soa.payerCode != '' &&  $scope.soa.payergroupcode != ''){
            logger.logError("Please select Either Payer or payer Group Code !..");
        }
        else  if($scope.soa.payerCode != '' ||  $scope.soa.payergroupcode != ''){
                $http.post('app/receivable/sendSOA', $scope.soa).success(function(data) {
                    if(data.success){
                        logger.logSuccess("Mail sent successfully!");
                    }else{
                        logger.logError("Mail not Sent"); 
                    }
                        
                }).error(function(data) {
                    logger.logError("Error Please Try Again");
                });
            }else{
                logger.logError("Please select Payer or payer Group Code !..");
            }
       /* }else {
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew(trialBalanceForm.$validationSummary), 555000, 'trustedHtml');
        }*/
    };
    
    $scope.sendBulkMail =function(){
        debugger;
        $scope.soa.bulkInvoice=[];
        
        $scope.soa.companyCode='';
        if($scope.soa.companyCodes.length>0){
            $scope.soa.companyCode=$scope.soa.companyCodes[0];
        }
        console.log($scope.soa.companyCode);
        
        var ids = jQuery("#soaConsolidatedGrid").jqGrid('getGridParam', 'selarrrow');
        for (var i = 0; i < ids.length; i++) 
        {
            debugger;
            var rowId = ids[i];
            var rowData = jQuery('#soaConsolidatedGrid').jqGrid ('getRowData', rowId);
            var data = {};
            data["id"] = rowData.transactionNo;
            data["text"] = rowData.transactionNo;
            $scope.soa.bulkInvoice.push(data)
        }
        console.log($scope.soa);
        
       $http.post('app/receivable/bulkMail2', $scope.soa).success(function(data) {
            if(data.success){
                logger.logSuccess("Mail sent successfully!");
            }else{
                logger.logError("Mail not Sent"); 
            }
                
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }
    
    $scope.viewsoaCustomerReport = function(trialBalanceForm){
    	$scope.soa.soacheck=true;
        debugger;
        $scope.soa.fromDate =  $scope.returnEmptyForUndefined($("#txtFromDate").val());
        $scope.soa.toDate =   $scope.returnEmptyForUndefined($("#txtToDate").val());
        $scope.isConsolidated =false;
        $scope.soa.companyCode='';
        if($scope.soa.companyCodes.length>0){
            $scope.soa.companyCode=$scope.soa.companyCodes[0];
        }
        console.log($scope.soa.companyCode);
        
      //  if (new validationService().checkFormValidity(trialBalanceForm)) {
            if(!$scope.isPayementCentre){
                
                if( $scope.soa.companyCode !=''){
                  $http.post('app/receivable/getSOACustomerReport', $scope.soa).success(function(data) {
                if(data.success){
                    debugger;
                    $("#soaCustomerGrid").jqGrid('clearGridData'); 
                    if($scope.soa.usercomp == 'C0001' || $scope.soa.usercomp == 'C0002'){
                        $scope.populateSubLedgerGrid(data.lCustomerReportList); 
                    }
                    else{
                        $scope.populateSubLedgerGridOthers(data.lCustomerReportList); 
                    }
                    $scope.soa.soacheck=false;
                    
                }else{
                    
                } }).error(function(data) {
                logger.logError("Error Please Try Again");
                $scope.soa.soacheck=false;
            });
           }
                else{
                    logger.logError("Please select Company");
                    $scope.soa.soacheck=false;
            }
         } else {
                
                if( $scope.soa.paymentCode !=''){
                    $http.post('app/receivable/getSOACustomerReport', $scope.soa).success(function(data) {
                        if(data.success){
                            debugger;
                            $("#soaCustomerGrid").jqGrid('clearGridData'); 
                            if($scope.soa.usercomp == 'C0001' || $scope.soa.usercomp == 'C0002'){
                                $scope.populateSubLedgerGridPCWise(data.lCustomerReportList);
                            }
                            else{
                                $scope.populateSubLedgerGridPCWiseOthers(data.lCustomerReportList);
                            }
                            
                        }else{
                            
                        }
                        
                    }).error(function(data) {
                        logger.logError("Error Please Try Again");
                        $scope.soa.soacheck=false;
                    });
                
                }
                else{
                    logger.logError("Please select Payment centre");
                    $scope.soa.soacheck=false;
            }
            }
      /*  }else {
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew(trialBalanceForm.$validationSummary), 555000, 'trustedHtml');
        }*/
    };
    
    $scope.viewsoaConsolidated = function(){
    	$scope.soa.soaviewcheck=true;
        debugger;
        $scope.soa.fromDate =  $scope.returnEmptyForUndefined($("#txtFromDate").val());
        $scope.soa.toDate =   $scope.returnEmptyForUndefined($("#txtToDate").val());
        
        $scope.soa.companyCode='';
        if($scope.soa.companyCodes.length>0){
            $scope.soa.companyCode=$scope.soa.companyCodes.join(",");
        }
        console.log($scope.soa.companyCode);
        
        if($scope.soa.isInvoiceAmount){
            if(!$scope.isPayementCentre){
                $scope.isConsolidated =true;
                if( $scope.soa.companyCode !=''){
                    $http.post('app/receivable/getSOAConsolidatedReport', $scope.soa).success(function(data) {
                        if(data.success){
                            debugger;
                            console.log(data.lCustomerDtlReportList);
                            $scope.outStandingList = data.lCustomerDtlReportList;
                            $("#soaConsolidatedGridinv").jqGrid('clearGridData'); 
                            if($scope.soa.usercomp == 'C0001' || $scope.soa.usercomp == 'C0002'){
                                $scope.populatesoaConsolidatedGridInv(data.lCustomerDtlReportList); 
                            }
                            else{
                                $scope.populatesoaConsolidatedGridInvOthers(data.lCustomerDtlReportList); 
                            }
                            $scope.soa.soaviewcheck=false;
                        }else{
                            
                        }
                        
                    }).error(function(data) {
                        logger.logError("Error Please Try Again");
                        $scope.soa.soaviewcheck=false;
                    });
                }else{
                        logger.logError("Please select Company");
                        $scope.soa.soaviewcheck=false;
                }
            }else{
                $scope.isConsolidated =true;
                if( $scope.soa.paymentCode !=''){
                    $http.post('app/receivable/getSOAConsolidatedReportPaymentCentre', $scope.soa).success(function(data) {
                        if(data.success){
                            debugger;
                            console.log(data.lCustomerDtlReportList);
                            $("#soaConsolidatedGridinv").jqGrid('clearGridData'); 
                            if($scope.soa.usercomp == 'C0001' || $scope.soa.usercomp == 'C0002'){
                                $scope.populatesoaConsolidatedGridInvPCWise(data.lCustomerDtlReportList);
                                }
                            else{
                                $scope.populatesoaConsolidatedGridInvPCWiseOthers(data.lCustomerDtlReportList); 
                            }
                        }else{
                            
                        }
                        $scope.soa.soaviewcheck=false;
                    }).error(function(data) {
                        logger.logError("Error Please Try Again");
                        $scope.soa.soaviewcheck=false;
                    });R
                }else{
                        logger.logError("Please select Payment centre");
                        $scope.soa.soaviewcheck=false;
                }
            }
        }else{
            if(!$scope.isPayementCentre){
                $scope.isConsolidated =true;
                if( $scope.soa.companyCode !=''){
                    $http.post('app/receivable/getSOAConsolidatedReport', $scope.soa).success(function(data) {
                        if(data.success){
                            debugger;
                            console.log("data.lCustomerDtlReportList***********");
                            console.log(data.lCustomerDtlReportList);
                            $scope.outStandingList = data.lCustomerDtlReportList;
                            $("#soaConsolidatedGrid").jqGrid('clearGridData'); 
                            if($scope.soa.usercomp == 'C0001' || $scope.soa.usercomp == 'C0002'){
                                $scope.populatesoaConsolidatedGrid(data.lCustomerDtlReportList);
                                }
                            else{
                                $scope.populatesoaConsolidatedGridOthers(data.lCustomerDtlReportList); 
                            }
                            
                        }else{
                            
                        }
                        $scope.soa.soaviewcheck=false;
                    }).error(function(data) {
                        logger.logError("Error Please Try Again");
                        $scope.soa.soaviewcheck=false;
                    });
                }else{
                        logger.logError("Please select Company");
                        $scope.soa.soaviewcheck=false;
                }
            }else{
                $scope.isConsolidated =true;
                if( $scope.soa.paymentCode !=''){
                    $http.post('app/receivable/getSOAConsolidatedReportPaymentCentre', $scope.soa).success(function(data) {
                        if(data.success){
                            debugger;
                            console.log(data.lCustomerDtlReportList);
                            $("#soaConsolidatedGrid").jqGrid('clearGridData'); 
                            if($scope.soa.usercomp == 'C0001' || $scope.soa.usercomp == 'C0002'){
                                $scope.populatesoaConsolidatedGridPCWISE(data.lCustomerDtlReportList);
                                }
                            else{
                                $scope.populatesoaConsolidatedGridPCWISEOthers(data.lCustomerDtlReportList);
                            }
                            
                        }else{
                            
                        }
                        $scope.soa.soaviewcheck=false;
                    }).error(function(data) {
                        logger.logError("Error Please Try Again");
                        $scope.soa.soaviewcheck=false;
                    });
                }else{
                        logger.logError("Please select Payment centre");
                        $scope.soa.soaviewcheck=false;
                }
            }
        }
        
        
    };

    $scope.viewsoaConsolidatedIws = function(){

        debugger;
        $scope.soa.fromDate =  $scope.returnEmptyForUndefined($("#txtFromDate").val());
        $scope.soa.toDate =   $scope.returnEmptyForUndefined($("#txtToDate").val());
        
        $scope.soa.companyCode='';
        if($scope.soa.companyCodes.length>0){
            $scope.soa.companyCode=$scope.soa.companyCodes[0];
        }
        console.log($scope.soa.companyCode);
        
        if($scope.soa.isInvoiceAmount){
            if(!$scope.isPayementCentre){
                $scope.isConsolidated =true;
                if( $scope.soa.companyCode !=''){
                    $http.post('app/receivable/getSOAConsolidatedReportIws', $scope.soa).success(function(data) {
                        if(data.success){
                            debugger;
                            console.log(data.lCustomerDtlReportList);
                            $scope.outStandingList = data.lCustomerDtlReportList;
                            $("#soaConsolidatedGridinv").jqGrid('clearGridData'); 
                            $scope.populatesoaConsolidatedGridInv(data.lCustomerDtlReportList);
                        }else{
                            
                        }
                        
                    }).error(function(data) {
                        logger.logError("Error Please Try Again");
                    });
                }else{
                        logger.logError("Please select Company");
                }
            }else{
                $scope.isConsolidated =true;
                if( $scope.soa.paymentCode !=''){
                    $http.post('app/receivable/getSOAConsolidatedReportPaymentCentreIws', $scope.soa).success(function(data) {
                        if(data.success){
                            debugger;
                            console.log(data.lCustomerDtlReportList);
                            $("#soaConsolidatedGridinv").jqGrid('clearGridData'); 
                            $scope.populatesoaConsolidatedGridInv(data.lCustomerDtlReportList);
                        }else{
                            
                        }
                        
                    }).error(function(data) {
                        logger.logError("Error Please Try Again");
                    });
                }else{
                        logger.logError("Please select Payment centre");
                }
            }
        }else{
            if(!$scope.isPayementCentre){
                $scope.isConsolidated =true;
                if( $scope.soa.companyCode !=''){
                    $http.post('app/receivable/getSOAConsolidatedReportIws', $scope.soa).success(function(data) {
                        if(data.success){
                            debugger;
                            console.log(data.lCustomerDtlReportList);
                            $scope.outStandingList = data.lCustomerDtlReportList;
                            $("#soaConsolidatedGrid").jqGrid('clearGridData'); 
                            $scope.populatesoaConsolidatedGrid(data.lCustomerDtlReportList);
                        }else{
                            
                        }
                        
                    }).error(function(data) {
                        logger.logError("Error Please Try Again");
                    });
                }else{
                        logger.logError("Please select Company");
                }
            }else{
                $scope.isConsolidated =true;
                if( $scope.soa.paymentCode !=''){
                    $http.post('app/receivable/getSOAConsolidatedReportPaymentCentreIws', $scope.soa).success(function(data) {
                        if(data.success){
                            debugger;
                            console.log(data.lCustomerDtlReportList);
                            $("#soaConsolidatedGrid").jqGrid('clearGridData'); 
                            $scope.populatesoaConsolidatedGrid(data.lCustomerDtlReportList);
                        }else{
                            
                        }
                        
                    }).error(function(data) {
                        logger.logError("Error Please Try Again");
                    });
                }else{
                        logger.logError("Please select Payment centre");
                }
            }
        }
        
    }
    
    $scope.exportsoaCustomerExcel = function(trialBalanceForm){
    	$scope.soa.soaexpcheck=true;
        debugger;
        $scope.soa.fromDate =  $scope.returnEmptyForUndefined($("#txtFromDate").val());
        $scope.soa.toDate =   $scope.returnEmptyForUndefined($("#txtToDate").val());

        $scope.soa.companyCode='';
        if($scope.soa.companyCodes.length>0){
            $scope.soa.companyCode=$scope.soa.companyCodes[0];
        }
        console.log($scope.soa.companyCode);
        
        if( $scope.soa.companyCode ==''){
            logger.logError("Please select Company");
        }else{
        //if (new validationService().checkFormValidity(trialBalanceForm)) {
            $http.post('app/receivable/exportSOACustomerReport',$scope.soa).success(function(data) {
                if(data){
                    debugger;
                    $("#SOACustomerExport").bind('click', function() {
                    });
                    $('#SOACustomerExport').simulateClick('click');
                    logger.logSuccess("Exported successfully!");
                    $scope.soa.soaexpcheck=false;
                }else{
                    logger.logSuccess("Failed to export");
                    $scope.soa.soaexpcheck=false;
                }
                
            }).error(function(data) {
                logger.logError("Error Please Try Again");
                $scope.soa.soaexpcheck=false;
            });
            /*  }
       else {
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew(trialBalanceForm.$validationSummary), 555000, 'trustedHtml');
        }*/
        }

    }
    
    $scope.isSOAExporting = false;
    $scope.exportsoapayerGroup = function(){
        debugger;
        $scope.soa.fromDate =  $scope.returnEmptyForUndefined($("#txtFromDate").val());
        $scope.soa.toDate =   $scope.returnEmptyForUndefined($("#txtToDate").val());
        $scope.soa.companyCode='';
        if($scope.soa.companyCodes.length>0){
            $scope.soa.companyCode=$scope.soa.companyCodes[0];
        }
        console.log($scope.soa.companyCode);
        
        console.log($scope.soa);
        $scope.soa.expFlag = 'G';
        
        if( $scope.soa.companyCode ==''){
            logger.logError("Please select Company");
        }else{
		$scope.isSOAExporting = true;
            $http.post('app/receivable/exportSOAPayerGroupReport',$scope.soa).success(function(data) {
                if(data){
                    debugger;
                    $("#SOACustomerExport").bind('click', function() {
                    });
                    $('#SOACustomerExport').simulateClick('click');
                    logger.logSuccess("Exported successfully!");
                }else{
                    logger.logSuccess("Failed to export");
                }
                $scope.isSOAExporting = false;
            }).error(function(data) {
                logger.logError("Error Please Try Again");
                $scope.isSOAExporting = false;
            });
        }
            
       }
    
    
    $scope.exportCustomerAgeWiseExcel = function(){
    	$scope.soa.soaexagecheck=true;

        debugger;
        $scope.soa.fromDate =  $scope.returnEmptyForUndefined($("#txtFromDate").val());
        $scope.soa.toDate =   $scope.returnEmptyForUndefined($("#txtToDate").val());
        $scope.soa.companyCode='';
        if($scope.soa.companyCodes.length>0){
            $scope.soa.companyCode=$scope.soa.companyCodes.join(",");
        }
        console.log($scope.soa.companyCode);
        
        console.log($scope.soa);
        $scope.soa.expFlag = 'G';
        
        if( $scope.soa.companyCode ==''){
            logger.logError("Please select Company");
        }else{
            $http.post('app/receivable/exportCustomerAgeWiseExcel',$scope.soa).success(function(data) {
                if(data){
                    debugger;
                    $("#SOACustomerExport").bind('click', function() {
                    });
                    $('#SOACustomerExport').simulateClick('click');
                    logger.logSuccess("Exported successfully!");
                    $scope.soa.soaexagecheck=false;
                }else{
                    logger.logSuccess("Failed to export");
                    $scope.soa.soaexagecheck=false;
                }
                
            }).error(function(data) {
                logger.logError("Error Please Try Again");
                $scope.soa.soaexagecheck=false;
            });
        }
            
       }
    
    $scope.exportsoaConsolidatedExcel = function(){
    	$scope.soa.soaexccheck=true;

        debugger;
        $scope.soa.fromDate =  $scope.returnEmptyForUndefined($("#txtFromDate").val());
        $scope.soa.toDate =   $scope.returnEmptyForUndefined($("#txtToDate").val());
        console.log($scope.soa);
        $scope.soa.expFlag = 'G';
        
        $scope.soa.companyCode='';
        if($scope.soa.companyCodes.length>0){
            $scope.soa.companyCode=$scope.soa.companyCodes.join(",");
        }
        console.log($scope.soa.companyCode);
        
        if(!$scope.isPayementCentre){
        if( $scope.soa.companyCode !=''){
            $http.post('app/receivable/exportSOAconsolidatedReport',$scope.soa).success(function(data) {
                if(data){
                    debugger;
                    $("#SOACustomerExport").bind('click', function() {
                    });
                    $('#SOACustomerExport').simulateClick('click');
                    logger.logSuccess("Exported successfully!");
                    $scope.soa.soaexccheck=false;

                }else{
                    logger.logSuccess("Failed to export");
                    $scope.soa.soaexccheck=false;

                }
                
            }).error(function(data) {
                logger.logError("Error Please Try Again");
                $scope.soa.soaexccheck=false;

            });
        }
            else{
                logger.logError("Please select Company");
                $scope.soa.soaexccheck=false;

        }
        }else{  if( $scope.soa.paymentCode !=''){
            $http.post('app/receivable/exportSOAconsolidatedReportPaymentCentre',$scope.soa).success(function(data) {
                if(data){
                    debugger;
                    $("#SOACustomerExport").bind('click', function() {
                    });
                    $('#SOACustomerExport').simulateClick('click');
                    logger.logSuccess("Exported successfully!");
                    $scope.soa.soaexccheck=false;

                }else{
                    logger.logSuccess("Failed to export");
                    $scope.soa.soaexccheck=false;

                }
                
            }).error(function(data) {
                logger.logError("Error Please Try Again");
                $scope.soa.soaexccheck=false;

            });
        }
            else{
                logger.logError("Please select Payment centre");
                $scope.soa.soaexccheck=false;

        }
       }
       
    }
    
    $scope.exportsoaConsolidatedExcelFdr = function(){
    	$scope.soa.soacheck=true;

        debugger;
        $scope.soa.fromDate =  $scope.returnEmptyForUndefined($("#txtFromDate").val());
        $scope.soa.toDate =   $scope.returnEmptyForUndefined($("#txtToDate").val());
        console.log($scope.soa);
        $scope.soa.expFlag = 'F';
        
        $scope.soa.companyCode='';
        if($scope.soa.companyCodes.length>0){
            $scope.soa.companyCode=$scope.soa.companyCodes[0];
        }
        console.log($scope.soa.companyCode);
        
        if(!$scope.isPayementCentre){
        if( $scope.soa.companyCode !=''){
            $http.post('app/receivable/exportSOAconsolidatedReport',$scope.soa).success(function(data) {
                if(data){
                    debugger;
                    $("#SOACustomerExport").bind('click', function() {
                    });
                    $('#SOACustomerExport').simulateClick('click');
                    logger.logSuccess("Exported successfully!");
                    $scope.soa.soacheck=false;
                }else{
                    logger.logSuccess("Failed to export");
                    $scope.soa.soacheck=false;
                }
                
            }).error(function(data) {
                logger.logError("Error Please Try Again");
                $scope.soa.soacheck=false;
            });
        }
            else{
                logger.logError("Please select Company");
                $scope.soa.soacheck=false;
        }
        }else{  if( $scope.soa.paymentCode !=''){
            $http.post('app/receivable/exportSOAconsolidatedReportPaymentCentre',$scope.soa).success(function(data) {
                if(data){
                    debugger;
                    $("#SOACustomerExport").bind('click', function() {
                    });
                    $('#SOACustomerExport').simulateClick('click');
                    logger.logSuccess("Exported successfully!");
                    $scope.soa.soacheck=false;
                }else{
                    logger.logSuccess("Failed to export");
                    $scope.soa.soacheck=false;
                }
                
            }).error(function(data) {
                logger.logError("Error Please Try Again");
                $scope.soa.soacheck=false;
            });
        }
            else{
                logger.logError("Please select Payment centre");
                $scope.soa.soacheck=false;
        }
       }
       
    }
    
    $scope.dubai =false;
    $scope.exportsoaConsolidatedExcelAdrian = function(){
        debugger;
     $scope.soa.fromDate =  $scope.returnEmptyForUndefined($("#txtFromDate").val());
        $scope.soa.toDate =   $scope.returnEmptyForUndefined($("#txtToDate").val());
        $scope.soa.companyCode='';
        if($scope.soa.companyCodes.length>0){
            $scope.soa.companyCode=$scope.soa.companyCodes[0];
        }
        console.log($scope.soa.companyCode);
        
        console.log($scope.soa);
        $scope.dubai =true;

        
        if(!$scope.isPayementCentre){
        if( $scope.soa.companyCode !=''){
            $http.post('app/receivable/exportSOAconsolidatedReportAdrian',$scope.soa).success(function(data) {
                if(data){
                    debugger;
                    $("#SOACustomerExportAdrian").bind('click', function() {
                    });
                    $('#SOACustomerExportAdrian').simulateClick('click');
                    logger.logSuccess("Exported successfully!");
                }else{
                    logger.logSuccess("Failed to export");
                }
                
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        }
            else{
                logger.logError("Please select Company");
        }
        }else{  if( $scope.soa.paymentCode !=''){
            $http.post('app/receivable/exportSOAconsolidatedReportPaymentCentre',$scope.soa).success(function(data) {
                if(data){
                    debugger;
                    $("#SOACustomerExport").bind('click', function() {
                    });
                    $('#SOACustomerExport').simulateClick('click');
                    logger.logSuccess("Exported successfully!");
                }else{
                    logger.logSuccess("Failed to export");
                }
                
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        }
            else{
                logger.logError("Please select Payment centre");
        }
       }
       
    }
    
   
    
    
    $scope.exportreceivable = function(){
        debugger;
       //$scope.soa.fromDate =  $scope.returnEmptyForUndefined($("#txtFromDate").val());
        $scope.soa.toDate =   $scope.returnEmptyForUndefined($("#txtToDate").val());
        
        $scope.soa.companyCode='';
        if($scope.soa.companyCodes.length>0){
            $scope.soa.companyCode=$scope.soa.companyCodes[0];
        }
        console.log($scope.soa.companyCode);
        
        console.log($scope.soa);
        
      
        if( $scope.soa.toDate !=''){
            $http.post('app/receivable/exportreceivable',$scope.soa).success(function(data) {
                if(data){
                    debugger;
                    $("#SOACustomerExport1").bind('click', function() {
                    });
                    $('#SOACustomerExport1').simulateClick('click');
                    logger.logSuccess("Exported successfully!");
                }else{
                    logger.logSuccess("Failed to export");
                }
                
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        }
            else{
                logger.logError("Please select To date");
        }
        
       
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
    
    
    $scope.exportCustomertrade1AgeWiseExcel = function(){
    	$scope.soa.soaextradecheck=true;

        debugger;
     $scope.soa.fromDate =  $scope.returnEmptyForUndefined($("#txtFromDate").val());
        $scope.soa.toDate =   $scope.returnEmptyForUndefined($("#txtToDate").val());
        $scope.soa.companyCode='';
        if($scope.soa.companyCodes.length>0){
            $scope.soa.companyCode=$scope.soa.companyCodes[0];
        }
        console.log($scope.soa.companyCode);
        
        console.log($scope.soa);
        $scope.dubai =true;
        if( $scope.soa.companyCode !=''){
            $http.post('app/receivable/exportCustomertrade1AgeWiseExcel',$scope.soa).success(function(data) {
                if(data){
                    debugger;
                    $("#SOACustomerExportTrade").bind('click', function() {
                    });
                    $('#SOACustomerExportTrade').simulateClick('click');
                    logger.logSuccess("Exported successfully!");
                    $scope.soa.soaextradecheck=false;
                }else{
                    logger.logSuccess("Failed to export");
                    $scope.soa.soaextradecheck=false;
                }
                
            }).error(function(data) {
                logger.logError("Error Please Try Again");
                $scope.soa.soaextradecheck=false;
            });
        }
            else{
                logger.logError("Please select Company");
                $scope.soa.soaextradecheck=false;
        }
       
       
    }
    
    $scope.returnEmptyForUndefined=function(value){
        if(value==undefined)
            value="";
        
        return value;
    }
    
    $scope.populateSubLedgerGrid = function(ListData){
        debugger;
        var data=[];
        $("#soaCustomerGrid").jqGrid({
            data: ListData,
            datatype: "local",
            multiboxonly: false,
            autowidth: true,
            height: '100%',
            rowList: [50, 100, 150, 300, 500, "1000000:All"], rowNum: 150,
            multiselect: false,
            loadonce: true,
            gridview:true,
            colNames : [ 'Payer Code', 'Payer Name','Current balance','Current balance (AED)','Payment Center'],
            colModel:[
                {name:'customerCode',index:'customerCode', width:80, align:"left",searchoptions:{sopt:['cn']},
                    formatter: function(cellvalue, options, rowObject) {
                        if (cellvalue && cellvalue !== 'TOTAL') {
                            var name = (rowObject.customerName || '').replace(/'/g, "\\'");
                            return '<a href="javascript:void(0)" onclick="angular.element(document.getElementById(\'soaCustomerGrid\')).scope().openPayerBreakup(\'' + cellvalue + '\',\'' + name + '\')" style="color:#2c6496;text-decoration:underline;cursor:pointer;">' + cellvalue + '</a>';
                        }
                        return cellvalue;
                    }
                },
                {name:'customerName',index:'customerName', width:80, align:"left",searchoptions:{sopt:['cn']},hidden:false},
               
                {name:'balanceAmount',index:'balanceAmount', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:($scope.soa.currency==='AED'), formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                {name:'balanceAmountAed',index:'balanceAmountAed', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:($scope.soa.currency!=='AED'), formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                {name:'paymentcentername',index:'paymentcentername', width:80,align:"left", searchoptions:{sopt:['cn']},hidden:false},
                ],
            pager: "#soaCustomerPage",
            viewrecords: true,
            ignoreCase: true,
            subGrid: true,
            subGridOptions: {
                "plusicon" : 'ui-icon-plus',
                "minusicon" : 'ui-icon-minus'
            },
            loadComplete: function () {
                var $grid = $('#soaCustomerGrid');
                var credit = $grid.jqGrid('getCol', 'bcCredit', false, 'sum');
                var debit = $grid.jqGrid('getCol', 'bcDebit', false, 'sum');
                var difference = debit - credit;
            },
          
            subGridRowExpanded: function(subgrid_id, row_id) {
                debugger;
                var subgrid_table_id, pager_id; subgrid_table_id = subgrid_id+"_t";
                pager_id = "p_"+subgrid_table_id;
                var rowData = jQuery('#soaCustomerGrid').jqGrid('getLocalRow', row_id);
                $scope.soa.filterPayerCode =rowData.customerCode;
                $scope.soa.filterCustomerCode =$scope.soa.customerCode;
                $("#"+subgrid_id).html("<table id='"+subgrid_table_id+"' class='scroll'></table><div id='"+pager_id+"' class='scroll'></div>");
                $http.post('app/receivable/getSOACustomerDtlReport',$scope.soa).success(function(data) {
                 if(data.success){
                     debugger;
                     var dtllist =data.lCustomerDtlReportList;
                     console.log(dtllist);
                     $("#"+subgrid_table_id).jqGrid({
                     datatype: "local",
                     data: dtllist,
                     colNames:['Transaction No.','Transaction Date','Transaction Amount','Transaction Amount (AED)','Received Amount','Received Amount (AED)','Balance Amount','Balance Amount (AED)','Age in Days','Vessel','Voyage','Pol','Pod','Sailing Date','Service','Location','Agent'],
                     colModel:[
                            {name:'transactionNo',index:'transactionNo', width:200, align:"left",searchoptions:{sopt:['cn']},classes: 'cursor-pointer'},

                            {name:'transactionDate',index:'transactionDate', width:200, align:"left",searchoptions:{sopt:['cn']},hidden:false},
                            {name:'transactionAmount',index:'transactionAmount', width:200, align:"left",searchoptions:{sopt:['cn']},hidden:($scope.soa.currency==='AED'), formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                            {name:'transactionAmountAed',index:'transactionAmountAed', width:200, align:"left",searchoptions:{sopt:['cn']},hidden:($scope.soa.currency!=='AED'), formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                            {name:'receivedAmount',index:'receivedAmount', width:200,align:"left", searchoptions:{sopt:['cn']},hidden:($scope.soa.currency==='AED'), formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                            {name:'receivedAmountAed',index:'receivedAmountAed', width:200,align:"left", searchoptions:{sopt:['cn']},hidden:($scope.soa.currency!=='AED'), formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                            {name:'balanceAmount',index:'balanceAmount', width:200,align:"left", searchoptions:{sopt:['cn']},hidden:($scope.soa.currency==='AED'), formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                            {name:'balanceAmountAed',index:'balanceAmountAed', width:200,align:"left", searchoptions:{sopt:['cn']},hidden:($scope.soa.currency!=='AED'), formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                            {name:'ageInDays',index:'exchangeRate', width:200, align:"right",searchoptions:{sopt:['cn']},hidden:false},
                            {name:'vessel',index:'bcDebit', width:200,align:"right", searchoptions:{sopt:['cn']},hidden:false},
                            {name:'voyage',index:'bcCredit', width:200,align:"right", searchoptions:{sopt:['cn']},hidden:false},

                            {name:'pol',index:'tcDebit', width:200,align:"right", searchoptions:{sopt:['cn']},hidden:false},
                            {name:'pod',index:'tcCredit', width:200,align:"right", searchoptions:{sopt:['cn']},hidden:false},
                            {name:'sailingDate',index:'sailingDate', width:100, align:"right",searchoptions:{sopt:['cn']},hidden:false},
                            {name:'service',index:'service', width:100, align:"right",searchoptions:{sopt:['cn']},hidden:false},
                            {name:'location',index:'location', width:100, align:"left",searchoptions:{sopt:['cn']}},
                    {name:'agentName',index:'agentName', width:140, align:"left",searchoptions:{sopt:['cn']},hidden:false},
                        ],
                     autowidth: true,
                     height: '100%',
                     pager: pager_id,
                     sortname: 'num',
                     sortorder: "asc",
                     onCellSelect: function(rowid, iCol){
                         var cm = jQuery("#"+subgrid_table_id).jqGrid("getGridParam", "colModel");
                         var cellValue = jQuery("#"+subgrid_table_id).jqGrid("getCell", rowid, "transactionNo");
                         var colName = cm[iCol];
                         if(colName.name=="transactionNo"){
                             utilsService.reportVoucherPrint(cellValue);
                         }
                     }
                     }).jqGrid('setGridParam', { data : dtllist }).trigger("reloadGrid");
                 }
                
                }).error(function(dtllist) {
                });
             }
        }).jqGrid('setGridParam', { data : ListData }).trigger("reloadGrid");
        
    }
    
    $scope.populateSubLedgerGridOthers = function(ListData){
        debugger;
        var data=[];
        $("#soaCustomerGrid").jqGrid({
            data: ListData,
            datatype: "local",
            multiboxonly: false,
            autowidth: true,
            height: '100%',
            rowList: [50, 100, 150, 300, 500, "1000000:All"], rowNum: 150,
            multiselect: false,
            loadonce: true,
            gridview:true,
            colNames : [ 'Payer Code', 'Payer Name','Current balance','Current balance (AED)','Payment Center'],
            colModel:[
                {name:'customerCode',index:'customerCode', width:80, align:"left",searchoptions:{sopt:['cn']},
                    formatter: function(cellvalue, options, rowObject) {
                        if (cellvalue && cellvalue !== 'TOTAL') {
                            var name = (rowObject.customerName || '').replace(/'/g, "\\'");
                            return '<a href="javascript:void(0)" onclick="angular.element(document.getElementById(\'soaCustomerGrid\')).scope().openPayerBreakup(\'' + cellvalue + '\',\'' + name + '\')" style="color:#2c6496;text-decoration:underline;cursor:pointer;">' + cellvalue + '</a>';
                        }
                        return cellvalue;
                    }
                },
                {name:'customerName',index:'customerName', width:80, align:"left",searchoptions:{sopt:['cn']},hidden:false},
               
                {name:'balanceAmount',index:'balanceAmount', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:($scope.soa.currency==='AED'), formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                {name:'balanceAmountAed',index:'balanceAmountAed', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:($scope.soa.currency!=='AED'), formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                {name:'paymentcentername',index:'paymentcentername', width:80,align:"left", searchoptions:{sopt:['cn']},hidden:false},
                ],
            pager: "#soaCustomerPage",
            viewrecords: true,
            ignoreCase: true,
            subGrid: true,
            subGridOptions: {
                "plusicon" : 'ui-icon-plus',
                "minusicon" : 'ui-icon-minus'
            },
            loadComplete: function () {
                var $grid = $('#soaCustomerGrid');
                var credit = $grid.jqGrid('getCol', 'bcCredit', false, 'sum');
                var debit = $grid.jqGrid('getCol', 'bcDebit', false, 'sum');
                var difference = debit - credit;
            },
          
            subGridRowExpanded: function(subgrid_id, row_id) {
                debugger;
                var subgrid_table_id, pager_id; subgrid_table_id = subgrid_id+"_t";
                pager_id = "p_"+subgrid_table_id;
                var rowData = jQuery('#soaCustomerGrid').jqGrid('getLocalRow', row_id);
                $scope.soa.filterPayerCode =rowData.customerCode;
                $scope.soa.filterCustomerCode =$scope.soa.customerCode;
                $("#"+subgrid_id).html("<table id='"+subgrid_table_id+"' class='scroll'></table><div id='"+pager_id+"' class='scroll'></div>");
                $http.post('app/receivable/getSOACustomerDtlReport',$scope.soa).success(function(data) {
                 if(data.success){
                     debugger;
                     var dtllist =data.lCustomerDtlReportList;
                     console.log(dtllist);
                     $("#"+subgrid_table_id).jqGrid({
                     datatype: "local",
                     data: dtllist,
                     colNames:['Transaction No.','Transaction Date','Transaction Amount','Transaction Amount (AED)','Received Amount','Received Amount (AED)','Balance Amount','Balance Amount (AED)','Age in Days','Vessel','Voyage','Pol','Pod','Sailing Date','Service','Location','Agent'],
                     colModel:[
                            {name:'referenceNo',index:'referenceNo', width:200, align:"left",searchoptions:{sopt:['cn']},classes: 'cursor-pointer'},

                            {name:'transactionDate',index:'transactionDate', width:200, align:"left",searchoptions:{sopt:['cn']},hidden:false},
                            {name:'transactionAmount',index:'transactionAmount', width:200, align:"left",searchoptions:{sopt:['cn']},hidden:($scope.soa.currency==='AED'), formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                            {name:'transactionAmountAed',index:'transactionAmountAed', width:200, align:"left",searchoptions:{sopt:['cn']},hidden:($scope.soa.currency!=='AED'), formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                            {name:'receivedAmount',index:'receivedAmount', width:200,align:"left", searchoptions:{sopt:['cn']},hidden:($scope.soa.currency==='AED'), formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                            {name:'receivedAmountAed',index:'receivedAmountAed', width:200,align:"left", searchoptions:{sopt:['cn']},hidden:($scope.soa.currency!=='AED'), formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                            {name:'balanceAmount',index:'balanceAmount', width:200,align:"left", searchoptions:{sopt:['cn']},hidden:($scope.soa.currency==='AED'), formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                            {name:'balanceAmountAed',index:'balanceAmountAed', width:200,align:"left", searchoptions:{sopt:['cn']},hidden:($scope.soa.currency!=='AED'), formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                            {name:'ageInDays',index:'exchangeRate', width:200, align:"right",searchoptions:{sopt:['cn']},hidden:false},
                            {name:'vessel',index:'bcDebit', width:200,align:"right", searchoptions:{sopt:['cn']},hidden:false},
                            {name:'voyage',index:'bcCredit', width:200,align:"right", searchoptions:{sopt:['cn']},hidden:false},

                            {name:'pol',index:'tcDebit', width:200,align:"right", searchoptions:{sopt:['cn']},hidden:false},
                            {name:'pod',index:'tcCredit', width:200,align:"right", searchoptions:{sopt:['cn']},hidden:false},
                            {name:'sailingDate',index:'sailingDate', width:100, align:"right",searchoptions:{sopt:['cn']},hidden:false},
                            {name:'service',index:'service', width:100, align:"right",searchoptions:{sopt:['cn']},hidden:false},
                            {name:'location',index:'location', width:100, align:"left",searchoptions:{sopt:['cn']}},
                    {name:'agentName',index:'agentName', width:140, align:"left",searchoptions:{sopt:['cn']},hidden:false},
                        ],
                     autowidth: true,
                     height: '100%',
                     pager: pager_id,
                     sortname: 'num',
                     sortorder: "asc",
                     onCellSelect: function(rowid, iCol){
                         var cm = jQuery("#"+subgrid_table_id).jqGrid("getGridParam", "colModel");
                         var cellValue = jQuery("#"+subgrid_table_id).jqGrid("getCell", rowid, "referenceNo");
                         var colName = cm[iCol];
                         if(colName.name=="referenceNo"){
                             utilsService.reportVoucherPrint(cellValue);
                         }
                     }
                     }).jqGrid('setGridParam', { data : dtllist }).trigger("reloadGrid");
                 }
                
                }).error(function(dtllist) {
                });
             }
        }).jqGrid('setGridParam', { data : ListData }).trigger("reloadGrid");
        
    }
    
    
    $scope.populateSubLedgerGridPCWise = function(ListData){
        debugger;
        var data=[];
        $("#soaCustomerGrid").jqGrid({
            data: ListData,
            datatype: "local",
            multiboxonly: false,
            autowidth: true,
            height: '100%',
            rowList: [50, 100, 150, 300, 500, "1000000:All"], rowNum: 150,
            multiselect: false,
            loadonce: true,
            gridview:true,
            colNames : [ 'Payer Code', 'Payer Name','Current balance','Current balance (AED)','Payment Center'],
            colModel:[
                {name:'customerCode',index:'customerCode', width:80, align:"left",searchoptions:{sopt:['cn']},
                    formatter: function(cellvalue, options, rowObject) {
                        if (cellvalue && cellvalue !== 'TOTAL') {
                            var name = (rowObject.customerName || '').replace(/'/g, "\\'");
                            return '<a href="javascript:void(0)" onclick="angular.element(document.getElementById(\'soaCustomerGrid\')).scope().openPayerBreakup(\'' + cellvalue + '\',\'' + name + '\')" style="color:#2c6496;text-decoration:underline;cursor:pointer;">' + cellvalue + '</a>';
                        }
                        return cellvalue;
                    }
                },
                {name:'customerName',index:'customerName', width:80, align:"left",searchoptions:{sopt:['cn']},hidden:false},
               
                {name:'balanceAmount',index:'balanceAmount', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:($scope.soa.currency==='AED'), formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                {name:'balanceAmountAed',index:'balanceAmountAed', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:($scope.soa.currency!=='AED'), formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                {name:'paymentcentername',index:'paymentcentername', width:80,align:"left", searchoptions:{sopt:['cn']},hidden:false},
                ],
            pager: "#soaCustomerPage",
            viewrecords: true,
            ignoreCase: true,
            subGrid: true,
            subGridOptions: {
                "plusicon" : 'ui-icon-plus',
                "minusicon" : 'ui-icon-minus'
            },
            loadComplete: function () {
                var $grid = $('#soaCustomerGrid');
                var credit = $grid.jqGrid('getCol', 'bcCredit', false, 'sum');
                var debit = $grid.jqGrid('getCol', 'bcDebit', false, 'sum');
                var difference = debit - credit;
            },
          
            subGridRowExpanded: function(subgrid_id, row_id) {
                debugger;
                var subgrid_table_id, pager_id; subgrid_table_id = subgrid_id+"_t";
                pager_id = "p_"+subgrid_table_id;
                var rowData = jQuery('#soaCustomerGrid').jqGrid('getLocalRow', row_id);
                $scope.soa.filterPayerCode =rowData.customerCode;
                $scope.soa.filterCustomerCode =$scope.soa.customerCode;
                $("#"+subgrid_id).html("<table id='"+subgrid_table_id+"' class='scroll'></table><div id='"+pager_id+"' class='scroll'></div>");
                $http.post('app/receivable/getSOACustomerDtlReport',$scope.soa).success(function(data) {
                 if(data.success){
                     debugger;
                     var dtllist =data.lCustomerDtlReportList;
                     console.log(dtllist);
                     $("#"+subgrid_table_id).jqGrid({
                     datatype: "local",
                     data: dtllist,
                     colNames:['Transaction No.','Reference No.','Transaction Date','Transaction Amount','Transaction Amount (AED)','Received Amount','Received Amount (AED)','Balance Amount','Balance Amount (AED)','Age in Days','Vessel','Voyage','Pol','Pod','Sailing Date','Service','Location','Agent'],
                     colModel:[
                            {name:'transactionNo',index:'transactionNo', width:200, align:"left",searchoptions:{sopt:['cn']},classes: 'cursor-pointer'},
                            {name:'referenceNo',index:'referenceNo', width:200, align:"left",searchoptions:{sopt:['cn']},classes: 'cursor-pointer'},

                            {name:'transactionDate',index:'transactionDate', width:200, align:"left",searchoptions:{sopt:['cn']},hidden:false},
                            {name:'transactionAmount',index:'transactionAmount', width:200, align:"left",searchoptions:{sopt:['cn']},hidden:($scope.soa.currency==='AED'), formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                            {name:'transactionAmountAed',index:'transactionAmountAed', width:200, align:"left",searchoptions:{sopt:['cn']},hidden:($scope.soa.currency!=='AED'), formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                            {name:'receivedAmount',index:'receivedAmount', width:200,align:"left", searchoptions:{sopt:['cn']},hidden:($scope.soa.currency==='AED'), formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                            {name:'receivedAmountAed',index:'receivedAmountAed', width:200,align:"left", searchoptions:{sopt:['cn']},hidden:($scope.soa.currency!=='AED'), formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                            {name:'balanceAmount',index:'balanceAmount', width:200,align:"left", searchoptions:{sopt:['cn']},hidden:($scope.soa.currency==='AED'), formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                            {name:'balanceAmountAed',index:'balanceAmountAed', width:200,align:"left", searchoptions:{sopt:['cn']},hidden:($scope.soa.currency!=='AED'), formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                            {name:'ageInDays',index:'exchangeRate', width:200, align:"right",searchoptions:{sopt:['cn']},hidden:false},
                            {name:'vessel',index:'bcDebit', width:200,align:"right", searchoptions:{sopt:['cn']},hidden:false},
                            {name:'voyage',index:'bcCredit', width:200,align:"right", searchoptions:{sopt:['cn']},hidden:false},

                            {name:'pol',index:'tcDebit', width:200,align:"right", searchoptions:{sopt:['cn']},hidden:false},
                            {name:'pod',index:'tcCredit', width:200,align:"right", searchoptions:{sopt:['cn']},hidden:false},
                            {name:'sailingDate',index:'sailingDate', width:100, align:"right",searchoptions:{sopt:['cn']},hidden:false},
                            {name:'service',index:'service', width:100, align:"right",searchoptions:{sopt:['cn']},hidden:false},
                            {name:'location',index:'location', width:100, align:"left",searchoptions:{sopt:['cn']}},
                    {name:'agentName',index:'agentName', width:140, align:"left",searchoptions:{sopt:['cn']},hidden:false},
                        ],
                     autowidth: true,
                     height: '100%',
                     pager: pager_id,
                     sortname: 'num',
                     sortorder: "asc",
                     onCellSelect: function(rowid, iCol){
                         var cm = jQuery("#"+subgrid_table_id).jqGrid("getGridParam", "colModel");
                         var transactionNoCell = jQuery("#"+subgrid_table_id).jqGrid("getCell", rowid, "transactionNo");
                         var colName = cm[iCol];
                         if(colName.name=="transactionNo"){
                             utilsService.reportVoucherPrint(transactionNoCell);
                         }
                     }
                     }).jqGrid('setGridParam', { data : dtllist }).trigger("reloadGrid");
                 }
                
                }).error(function(dtllist) {
                });
             }
        }).jqGrid('setGridParam', { data : ListData }).trigger("reloadGrid");
        
    }
    
    
    $scope.populateSubLedgerGridPCWiseOthers = function(ListData){
        debugger;
        var data=[];
        $("#soaCustomerGrid").jqGrid({
            data: ListData,
            datatype: "local",
            multiboxonly: false,
            autowidth: true,
            height: '100%',
            rowList: [50, 100, 150, 300, 500, "1000000:All"], rowNum: 150,
            multiselect: false,
            loadonce: true,
            gridview:true,
            colNames : [ 'Payer Code', 'Payer Name','Current balance','Current balance (AED)','Payment Center'],
            colModel:[
                {name:'payerCode',index:'payerCode', width:80, align:"left",searchoptions:{sopt:['cn']}},
                {name:'payerName',index:'payerName', width:80, align:"left",searchoptions:{sopt:['cn']},hidden:false},
               
                {name:'balanceAmount',index:'balanceAmount', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:($scope.soa.currency==='AED'), formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                {name:'balanceAmountAed',index:'balanceAmountAed', width:80,align:"right", searchoptions:{sopt:['cn']},hidden:($scope.soa.currency!=='AED'), formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                {name:'paymentcentername',index:'paymentcentername', width:80,align:"left", searchoptions:{sopt:['cn']},hidden:false},
                ],
            pager: "#soaCustomerPage",
            viewrecords: true,
            ignoreCase: true,
            subGrid: true,
            subGridOptions: {
                "plusicon" : 'ui-icon-plus',
                "minusicon" : 'ui-icon-minus'
            },
            loadComplete: function () {
                var $grid = $('#soaCustomerGrid');
                var credit = $grid.jqGrid('getCol', 'bcCredit', false, 'sum');
                var debit = $grid.jqGrid('getCol', 'bcDebit', false, 'sum');
                var difference = debit - credit;
            },
          
            subGridRowExpanded: function(subgrid_id, row_id) {
                debugger;
                var subgrid_table_id, pager_id; subgrid_table_id = subgrid_id+"_t";
                pager_id = "p_"+subgrid_table_id;
                var rowData = jQuery('#soaCustomerGrid').jqGrid('getLocalRow', row_id);
                $scope.soa.filterPayerCode =rowData.customerCode;
                $scope.soa.filterCustomerCode =$scope.soa.customerCode;
                $("#"+subgrid_id).html("<table id='"+subgrid_table_id+"' class='scroll'></table><div id='"+pager_id+"' class='scroll'></div>");
                $http.post('app/receivable/getSOACustomerDtlReport',$scope.soa).success(function(data) {
                 if(data.success){
                     debugger;
                     var dtllist =data.lCustomerDtlReportList;
                     console.log(dtllist);
                     $("#"+subgrid_table_id).jqGrid({
                     datatype: "local",
                     data: dtllist,
                     colNames:['Transaction No.','Transaction Date','Transaction Amount','Transaction Amount (AED)','Received Amount','Received Amount (AED)','Balance Amount','Balance Amount (AED)','Age in Days','Vessel','Voyage','Pol','Pod','Sailing Date','Service','Location','Agent'],
                     colModel:[
                            {name:'referenceNo',index:'referenceNo', width:200, align:"left",searchoptions:{sopt:['cn']},classes: 'cursor-pointer'},

                            {name:'transactionDate',index:'transactionDate', width:200, align:"left",searchoptions:{sopt:['cn']},hidden:false},
                            {name:'transactionAmount',index:'transactionAmount', width:200, align:"left",searchoptions:{sopt:['cn']},hidden:($scope.soa.currency==='AED'), formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                            {name:'transactionAmountAed',index:'transactionAmountAed', width:200, align:"left",searchoptions:{sopt:['cn']},hidden:($scope.soa.currency!=='AED'), formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                            {name:'receivedAmount',index:'receivedAmount', width:200,align:"left", searchoptions:{sopt:['cn']},hidden:($scope.soa.currency==='AED'), formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                            {name:'receivedAmountAed',index:'receivedAmountAed', width:200,align:"left", searchoptions:{sopt:['cn']},hidden:($scope.soa.currency!=='AED'), formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                            {name:'balanceAmount',index:'balanceAmount', width:200,align:"left", searchoptions:{sopt:['cn']},hidden:($scope.soa.currency==='AED'), formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                            {name:'balanceAmountAed',index:'balanceAmountAed', width:200,align:"left", searchoptions:{sopt:['cn']},hidden:($scope.soa.currency!=='AED'), formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                            {name:'ageInDays',index:'exchangeRate', width:200, align:"right",searchoptions:{sopt:['cn']},hidden:false},
                            {name:'vessel',index:'bcDebit', width:200,align:"right", searchoptions:{sopt:['cn']},hidden:false},
                            {name:'voyage',index:'bcCredit', width:200,align:"right", searchoptions:{sopt:['cn']},hidden:false},

                            {name:'pol',index:'tcDebit', width:200,align:"right", searchoptions:{sopt:['cn']},hidden:false},
                            {name:'pod',index:'tcCredit', width:200,align:"right", searchoptions:{sopt:['cn']},hidden:false},
                            {name:'sailingDate',index:'sailingDate', width:100, align:"right",searchoptions:{sopt:['cn']},hidden:false},
                            {name:'service',index:'service', width:100, align:"right",searchoptions:{sopt:['cn']},hidden:false},
                            {name:'location',index:'location', width:100, align:"left",searchoptions:{sopt:['cn']}},
                    {name:'agentName',index:'agentName', width:140, align:"left",searchoptions:{sopt:['cn']},hidden:false},
                        ],
                     autowidth: true,
                     height: '100%',
                     pager: pager_id,
                     sortname: 'num',
                     sortorder: "asc",
                     onCellSelect: function(rowid, iCol){
                         var cm = jQuery("#"+subgrid_table_id).jqGrid("getGridParam", "colModel");
                         var cellValue = jQuery("#"+subgrid_table_id).jqGrid("getCell", rowid, "referenceNo");
                         var colName = cm[iCol];
                         if(colName.name=="referenceNo"){
                             utilsService.reportVoucherPrint(cellValue);
                         }
                     }
                     }).jqGrid('setGridParam', { data : dtllist }).trigger("reloadGrid");
                 }
                
                }).error(function(dtllist) {
                });
             }
        }).jqGrid('setGridParam', { data : ListData }).trigger("reloadGrid");
        
    }
    $scope.populatesoaConsolidatedGrid = function(ListData){
        debugger;
        var data=[];
        $("#soaConsolidatedGrid").jqGrid({
            onCellSelect: function(rowid, iCol){
                var cm = jQuery("#soaConsolidatedGrid").jqGrid("getGridParam", "colModel");
                var cellValue = jQuery("#soaConsolidatedGrid").jqGrid("getCell", rowid, "transactionNo");
                var colName = cm[iCol];
                if(colName.name=="transactionNo"){
                    utilsService.reportVoucherPrint(cellValue);
                }
            },
            data: ListData,
            datatype: "local",
            multiboxonly: false,
            autowidth: true,
            height: '100%',
            rowList: [50, 100, 150, 300, 500, "1000000:All"], rowNum: 150,
            multiselect: true,
            loadonce: true,
            gridview:true,
            colNames:['Payer Code','Payer name','Transaction No.','Transaction Date','Inv Amt','TOTAL Amt','TOTAL Amt (AED)','TC Amount','Voyage','Pol','Pod','Sailing Date','Service','Age in Days','Country','Payment Center','Agent'],
            colModel:[
                    {name:'payerCode',index:'payerCode', width:100, align:"left",searchoptions:{sopt:['cn']}},
                    {name:'payerName',index:'payerName', width:200, align:"left",searchoptions:{sopt:['cn']},hidden:false},
                   
                   {name:'transactionNo',index:'transactionNo', width:100, align:"left",searchoptions:{sopt:['cn']},classes: 'cursor-pointer'},

                   {name:'transactionDate',index:'transactionDate', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:false},
                   {name:'transactionAmount',index:'transactionAmount', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:true, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                   {name:'balanceAmount',index:'balanceAmount', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:($scope.soa.currency==='AED'), formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                   {name:'balanceAmountAed',index:'balanceAmountAed', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:($scope.soa.currency!=='AED'), formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                   {name:'tcAmount',index:'tcAmount', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                   {name:'voyage',index:'bcCredit', width:200,align:"right", searchoptions:{sopt:['cn']},hidden:false},
                   {name:'pol',index:'pol', width:100,align:"left", searchoptions:{sopt:['cn']},hidden:false},
                   {name:'pod',index:'pod', width:100,align:"left", searchoptions:{sopt:['cn']},hidden:false},
                   {name:'sailingDate',index:'sailingDate', width:100, align:"right",searchoptions:{sopt:['cn']},hidden:false},
                   {name:'service',index:'service', width:100, align:"right",searchoptions:{sopt:['cn']},hidden:false},
                   {name:'ageInDays',index:'ageInDays', width:100, align:"right",searchoptions:{sopt:['cn']},hidden:false},
                   {name:'location',index:'location', width:100, align:"left",searchoptions:{sopt:['cn']}},
                   {name:'paymentcentername',index:'paymentcentername', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:false},
                    {name:'agentName',index:'agentName', width:140, align:"left",searchoptions:{sopt:['cn']},hidden:false},
               ],
            pager: "#soaConsolidatedPage",
            viewrecords: true,
            ignoreCase: true,
            
            loadComplete: function () {
                var $grid = $('#soaCustomerGrid');
                var credit = $grid.jqGrid('getCol', 'bcCredit', false, 'sum');
                var debit = $grid.jqGrid('getCol', 'bcDebit', false, 'sum');
                var difference = debit - credit;
            },
          
        }).jqGrid('setGridParam', { data : ListData }).trigger("reloadGrid");
    }
            
       
    $scope.populatesoaConsolidatedGridOthers = function(ListData){
        debugger;
        var data=[];
        $("#soaConsolidatedGrid").jqGrid({
            onCellSelect: function(rowid, iCol){
                var cm = jQuery("#soaConsolidatedGrid").jqGrid("getGridParam", "colModel");
                var cellValue = jQuery("#soaConsolidatedGrid").jqGrid("getCell", rowid, "referenceNo");
                var colName = cm[iCol];
                if(colName.name=="referenceNo"){
                    utilsService.reportVoucherPrint(cellValue);
                }
            },
            data: ListData,
            datatype: "local",
            multiboxonly: false,
            autowidth: true,
            height: '100%',
            rowList: [50, 100, 150, 300, 500, "1000000:All"], rowNum: 150,
            multiselect: true,
            loadonce: true,
            gridview:true,
            colNames:['Payer Code','Payer name','Transaction No.','Transaction Date','Inv Amt','TOTAL Amt','TOTAL Amt (AED)','TC Amount','Voyage','Pol','Pod','Sailing Date','Service','Age in Days','Country','Payment Center','Agent'],
            colModel:[
                    {name:'payerCode',index:'payerCode', width:100, align:"left",searchoptions:{sopt:['cn']}},
                    {name:'payerName',index:'payerName', width:200, align:"left",searchoptions:{sopt:['cn']},hidden:false},
                   
                   {name:'referenceNo',index:'referenceNo', width:100, align:"left",searchoptions:{sopt:['cn']},classes: 'cursor-pointer'},

                   {name:'transactionDate',index:'transactionDate', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:false},
                   {name:'transactionAmount',index:'transactionAmount', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:true, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                   {name:'balanceAmount',index:'balanceAmount', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:($scope.soa.currency==='AED'), formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                   {name:'balanceAmountAed',index:'balanceAmountAed', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:($scope.soa.currency!=='AED'), formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                   {name:'tcAmount',index:'tcAmount', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:false},
                   {name:'voyage',index:'bcCredit', width:200,align:"right", searchoptions:{sopt:['cn']},hidden:false},
                   {name:'pol',index:'pol', width:100,align:"left", searchoptions:{sopt:['cn']},hidden:false},
                   {name:'pod',index:'pod', width:100,align:"left", searchoptions:{sopt:['cn']},hidden:false},
                   {name:'sailingDate',index:'sailingDate', width:100, align:"right",searchoptions:{sopt:['cn']},hidden:false},
                   {name:'service',index:'service', width:100, align:"right",searchoptions:{sopt:['cn']},hidden:false},
                   {name:'ageInDays',index:'ageInDays', width:100, align:"right",searchoptions:{sopt:['cn']},hidden:false},
                   {name:'location',index:'location', width:100, align:"left",searchoptions:{sopt:['cn']}},
                   {name:'paymentcentername',index:'paymentcentername', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:false},
                    {name:'agentName',index:'agentName', width:140, align:"left",searchoptions:{sopt:['cn']},hidden:false},
               ],
            pager: "#soaConsolidatedPage",
            viewrecords: true,
            ignoreCase: true,
            
            loadComplete: function () {
                var $grid = $('#soaCustomerGrid');
                var credit = $grid.jqGrid('getCol', 'bcCredit', false, 'sum');
                var debit = $grid.jqGrid('getCol', 'bcDebit', false, 'sum');
                var difference = debit - credit;
            },
          
        }).jqGrid('setGridParam', { data : ListData }).trigger("reloadGrid");
    }
            
       
        
    $scope.populatesoaConsolidatedGridPCWISE = function(ListData){
        debugger;
        var data=[];
        $("#soaConsolidatedGrid").jqGrid({
            onCellSelect: function(rowid, iCol){
                var cm = jQuery("#soaConsolidatedGrid").jqGrid("getGridParam", "colModel");
                var transactionNoCell = jQuery("#soaConsolidatedGrid").jqGrid("getCell", rowid, "transactionNo");
                var colName = cm[iCol];
                if(colName.name=="transactionNo"){
                    utilsService.reportVoucherPrint(transactionNoCell);
                }
            },
            data: ListData,
            datatype: "local",
            multiboxonly: false,
            autowidth: true,
            height: '100%',
            rowList: [50, 100, 150, 300, 500, "1000000:All"], rowNum: 150,
            multiselect: true,
            loadonce: true,
            gridview:true,
            colNames:['Payer Code','Payer name','Transaction No.','Reference No.','Transaction Date','Inv Amt','TOTAL Amt','TOTAL Amt (AED)','TC Amount','Voyage','Pol','Pod','Sailing Date','Service','Age in Days','Country','Payment Center','Agent'],
            colModel:[
                    {name:'payerCode',index:'payerCode', width:100, align:"left",searchoptions:{sopt:['cn']}},
                    {name:'payerName',index:'payerName', width:200, align:"left",searchoptions:{sopt:['cn']},hidden:false},
                   
                   {name:'transactionNo',index:'transactionNo', width:100, align:"left",searchoptions:{sopt:['cn']},classes: 'cursor-pointer'},
                   {name:'referenceNo',index:'referenceNo', width:100, align:"left",searchoptions:{sopt:['cn']},classes: 'cursor-pointer'},

                   {name:'transactionDate',index:'transactionDate', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:false},
                   {name:'transactionAmount',index:'transactionAmount', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:true, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                   {name:'balanceAmount',index:'balanceAmount', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:($scope.soa.currency==='AED'), formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                   {name:'balanceAmountAed',index:'balanceAmountAed', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:($scope.soa.currency!=='AED'), formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                   {name:'tcAmount',index:'tcAmount', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                   {name:'voyage',index:'bcCredit', width:200,align:"right", searchoptions:{sopt:['cn']},hidden:false},
                   {name:'pol',index:'pol', width:100,align:"left", searchoptions:{sopt:['cn']},hidden:false},
                   {name:'pod',index:'pod', width:100,align:"left", searchoptions:{sopt:['cn']},hidden:false},
                   {name:'sailingDate',index:'sailingDate', width:100, align:"right",searchoptions:{sopt:['cn']},hidden:false},
                   {name:'service',index:'service', width:100, align:"right",searchoptions:{sopt:['cn']},hidden:false},
                   {name:'ageInDays',index:'ageInDays', width:100, align:"right",searchoptions:{sopt:['cn']},hidden:false},
                   {name:'location',index:'location', width:100, align:"left",searchoptions:{sopt:['cn']}},
                   {name:'paymentcentername',index:'paymentcentername', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:false},
                    {name:'agentName',index:'agentName', width:140, align:"left",searchoptions:{sopt:['cn']},hidden:false},
               ],
            pager: "#soaConsolidatedPage",
            viewrecords: true,
            ignoreCase: true,
            
            loadComplete: function () {
                var $grid = $('#soaCustomerGrid');
                var credit = $grid.jqGrid('getCol', 'bcCredit', false, 'sum');
                var debit = $grid.jqGrid('getCol', 'bcDebit', false, 'sum');
                var difference = debit - credit;
            },
          
        }).jqGrid('setGridParam', { data : ListData }).trigger("reloadGrid");
    }
           
    $scope.populatesoaConsolidatedGridPCWISEOthers = function(ListData){
        debugger;
        var data=[];
        $("#soaConsolidatedGrid").jqGrid({
            onCellSelect: function(rowid, iCol){
                var cm = jQuery("#soaConsolidatedGrid").jqGrid("getGridParam", "colModel");
                var cellValue = jQuery("#soaConsolidatedGrid").jqGrid("getCell", rowid, "referenceNo");
                var colName = cm[iCol];
                if(colName.name=="referenceNo"){
                    utilsService.reportVoucherPrint(cellValue);
                }
            },
            data: ListData,
            datatype: "local",
            multiboxonly: false,
            autowidth: true,
            height: '100%',
            rowList: [50, 100, 150, 300, 500, "1000000:All"], rowNum: 150,
            multiselect: true,
            loadonce: true,
            gridview:true,
            colNames:['Payer Code','Payer name','Transaction No.','Transaction Date','Inv Amt','TOTAL Amt','TOTAL Amt (AED)','TC Amount','Voyage','Pol','Pod','Sailing Date','Service','Age in Days','Country','Payment Center','Agent'],
            colModel:[
                    {name:'payerCode',index:'payerCode', width:100, align:"left",searchoptions:{sopt:['cn']}},
                    {name:'payerName',index:'payerName', width:200, align:"left",searchoptions:{sopt:['cn']},hidden:false},
                   
                   {name:'referenceNo',index:'referenceNo', width:100, align:"left",searchoptions:{sopt:['cn']},classes: 'cursor-pointer'},

                   {name:'transactionDate',index:'transactionDate', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:false},
                   {name:'transactionAmount',index:'transactionAmount', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:true, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                   {name:'balanceAmount',index:'balanceAmount', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:($scope.soa.currency==='AED'), formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                   {name:'balanceAmountAed',index:'balanceAmountAed', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:($scope.soa.currency!=='AED'), formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                   {name:'tcAmount',index:'tcAmount', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                   {name:'voyage',index:'bcCredit', width:200,align:"right", searchoptions:{sopt:['cn']},hidden:false},
                   {name:'pol',index:'pol', width:100,align:"left", searchoptions:{sopt:['cn']},hidden:false},
                   {name:'pod',index:'pod', width:100,align:"left", searchoptions:{sopt:['cn']},hidden:false},
                   {name:'sailingDate',index:'sailingDate', width:100, align:"right",searchoptions:{sopt:['cn']},hidden:false},
                   {name:'service',index:'service', width:100, align:"right",searchoptions:{sopt:['cn']},hidden:false},
                   {name:'ageInDays',index:'ageInDays', width:100, align:"right",searchoptions:{sopt:['cn']},hidden:false},
                   {name:'location',index:'location', width:100, align:"left",searchoptions:{sopt:['cn']}},
                   {name:'paymentcentername',index:'paymentcentername', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:false},
                    {name:'agentName',index:'agentName', width:140, align:"left",searchoptions:{sopt:['cn']},hidden:false},
               ],
            pager: "#soaConsolidatedPage",
            viewrecords: true,
            ignoreCase: true,
            
            loadComplete: function () {
                var $grid = $('#soaCustomerGrid');
                var credit = $grid.jqGrid('getCol', 'bcCredit', false, 'sum');
                var debit = $grid.jqGrid('getCol', 'bcDebit', false, 'sum');
                var difference = debit - credit;
            },
          
        }).jqGrid('setGridParam', { data : ListData }).trigger("reloadGrid");
    }
    
    $scope.populatesoaConsolidatedGridInv = function(ListData){
        debugger;
        var data=[];
        $("#soaConsolidatedGridinv").jqGrid({
            onCellSelect: function(rowid, iCol){
                var cm = jQuery("#soaConsolidatedGridinv").jqGrid("getGridParam", "colModel");
                var cellValue = jQuery("#soaConsolidatedGridinv").jqGrid("getCell", rowid, "transactionNo");
                var colName = cm[iCol];
                if(colName.name=="transactionNo"){
                    utilsService.reportVoucherPrint(cellValue);
                }
            },
            data: ListData,
            datatype: "local",
            multiboxonly: false,
            autowidth: true,
            height: '100%',
            rowList: [50, 100, 150, 300, 500, "1000000:All"], rowNum: 150,
            multiselect: true,
            loadonce: true,
            gridview:true,
            colNames:['Payer Code','Payer name','Transaction No.','Transaction Date','Inv Amt','TOTAL Amt','TOTAL Amt (AED)','TC Amount','Voyage','Pol','Pod','Sailing Date','Service','Age in Days','Country','Payment Center','Agent'],
            colModel:[
                    {name:'payerCode',index:'payerCode', width:100, align:"left",searchoptions:{sopt:['cn']}},
                    {name:'payerName',index:'payerName', width:200, align:"left",searchoptions:{sopt:['cn']},hidden:false},
                   {name:'transactionNo',index:'transactionNo', width:100, align:"left",searchoptions:{sopt:['cn']},classes: 'cursor-pointer'},

                   {name:'transactionDate',index:'transactionDate', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:false},
                   {name:'transactionAmount',index:'transactionAmount', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                   {name:'balanceAmount',index:'balanceAmount', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:($scope.soa.currency==='AED'), formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                   {name:'balanceAmountAed',index:'balanceAmountAed', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:($scope.soa.currency!=='AED'), formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                   {name:'tcAmount',index:'tcAmount', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                   {name:'voyage',index:'voyage', width:100,align:"left", searchoptions:{sopt:['cn']},hidden:false},
                   {name:'pol',index:'pol', width:100,align:"left", searchoptions:{sopt:['cn']},hidden:false},
                   {name:'pod',index:'pod', width:100,align:"left", searchoptions:{sopt:['cn']},hidden:false},
                   {name:'sailingDate',index:'sailingDate', width:100, align:"right",searchoptions:{sopt:['cn']},hidden:false},
                   {name:'service',index:'service', width:100, align:"right",searchoptions:{sopt:['cn']},hidden:false},
                   {name:'ageInDays',index:'ageInDays', width:100, align:"right",searchoptions:{sopt:['cn']},hidden:false},
                   {name:'location',index:'location', width:100, align:"left",searchoptions:{sopt:['cn']}},
                   {name:'paymentcentername',index:'paymentcentername', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:false},
                    {name:'agentName',index:'agentName', width:140, align:"left",searchoptions:{sopt:['cn']},hidden:false},
               ],
            pager: "#soaConsolidatedPageinv",
            viewrecords: true,
            ignoreCase: true, 
            loadComplete: function () {
                var $grid = $('#soaCustomerGridinv');
                var credit = $grid.jqGrid('getCol', 'bcCredit', false, 'sum');
                var debit = $grid.jqGrid('getCol', 'bcDebit', false, 'sum');
                var difference = debit - credit;
            },
          
        }).jqGrid('setGridParam', { data : ListData }).trigger("reloadGrid");
        
    }
    
    
    $scope.populatesoaConsolidatedGridInvOthers = function(ListData){
        debugger;
        var data=[];
        $("#soaConsolidatedGridinv").jqGrid({
            onCellSelect: function(rowid, iCol){
                var cm = jQuery("#soaConsolidatedGridinv").jqGrid("getGridParam", "colModel");
                var cellValue = jQuery("#soaConsolidatedGridinv").jqGrid("getCell", rowid, "referenceNo");
                var colName = cm[iCol];
                if(colName.name=="referenceNo"){
                    utilsService.reportVoucherPrint(cellValue);
                }
            },
            data: ListData,
            datatype: "local",
            multiboxonly: false,
            autowidth: true,
            height: '100%',
            rowList: [50, 100, 150, 300, 500, "1000000:All"], rowNum: 150,
            multiselect: true,
            loadonce: true,
            gridview:true,
            colNames:['Payer Code','Payer name','Transaction No.','Transaction Date','Inv Amt','TOTAL Amt','TOTAL Amt (AED)','TC Amount','Voyage','Pol','Pod','Sailing Date','Service','Age in Days','Country','Payment Center','Agent'],
            colModel:[
                    {name:'payerCode',index:'payerCode', width:100, align:"left",searchoptions:{sopt:['cn']}},
                    {name:'payerName',index:'payerName', width:200, align:"left",searchoptions:{sopt:['cn']},hidden:false},
                   {name:'referenceNo',index:'referenceNo', width:100, align:"left",searchoptions:{sopt:['cn']},classes: 'cursor-pointer'},
                   {name:'transactionDate',index:'transactionDate', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:false},
                   {name:'transactionAmount',index:'transactionAmount', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                   {name:'balanceAmount',index:'balanceAmount', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:($scope.soa.currency==='AED'), formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                   {name:'balanceAmountAed',index:'balanceAmountAed', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:($scope.soa.currency!=='AED'), formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                   {name:'tcAmount',index:'tcAmount', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                   {name:'voyage',index:'voyage', width:100,align:"left", searchoptions:{sopt:['cn']},hidden:false},
                   {name:'pol',index:'pol', width:100,align:"left", searchoptions:{sopt:['cn']},hidden:false},
                   {name:'pod',index:'pod', width:100,align:"left", searchoptions:{sopt:['cn']},hidden:false},
                   {name:'sailingDate',index:'sailingDate', width:100, align:"right",searchoptions:{sopt:['cn']},hidden:false},
                   {name:'service',index:'service', width:100, align:"right",searchoptions:{sopt:['cn']},hidden:false},
                   {name:'ageInDays',index:'ageInDays', width:100, align:"right",searchoptions:{sopt:['cn']},hidden:false},
                   {name:'location',index:'location', width:100, align:"left",searchoptions:{sopt:['cn']}},
                   {name:'paymentcentername',index:'paymentcentername', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:false},
                    {name:'agentName',index:'agentName', width:140, align:"left",searchoptions:{sopt:['cn']},hidden:false},
               ],
            pager: "#soaConsolidatedPageinv",
            viewrecords: true,
            ignoreCase: true,
            loadComplete: function () {
                var $grid = $('#soaCustomerGridinv');
                var credit = $grid.jqGrid('getCol', 'bcCredit', false, 'sum');
                var debit = $grid.jqGrid('getCol', 'bcDebit', false, 'sum');
                var difference = debit - credit;
            },
          
        }).jqGrid('setGridParam', { data : ListData }).trigger("reloadGrid");
        
    }
    
    
    $scope.populatesoaConsolidatedGridInvPCWise = function(ListData){
        debugger;
        var data=[];
        $("#soaConsolidatedGridinv").jqGrid({
            onCellSelect: function(rowid, iCol){
                var cm = jQuery("#soaConsolidatedGridinv").jqGrid("getGridParam", "colModel");
                var transactionNoCell = jQuery("#soaConsolidatedGridinv").jqGrid("getCell", rowid, "transactionNo");
                var colName = cm[iCol];
                if(colName.name=="transactionNo"){
                    utilsService.reportVoucherPrint(transactionNoCell);
                }
            },
            data: ListData,
            datatype: "local",
            multiboxonly: false,
            autowidth: true,
            height: '100%',
            rowList: [50, 100, 150, 300, 500, "1000000:All"], rowNum: 150,
            multiselect: true,
            loadonce: true,
            gridview:true,
            colNames:['Payer Code','Payer name','Transaction No.','Reference No.','Transaction Date','Inv Amt','TOTAL Amt','TOTAL Amt (AED)','TC Amount','Voyage','Pol','Pod','Sailing Date','Service','Age in Days','Country','Payment Center','Agent'],
            colModel:[
                    {name:'payerCode',index:'payerCode', width:100, align:"left",searchoptions:{sopt:['cn']}},
                    {name:'payerName',index:'payerName', width:200, align:"left",searchoptions:{sopt:['cn']},hidden:false},
                   {name:'transactionNo',index:'transactionNo', width:100, align:"left",searchoptions:{sopt:['cn']},classes: 'cursor-pointer'},
                   {name:'referenceNo',index:'referenceNo', width:100, align:"left",searchoptions:{sopt:['cn']},classes: 'cursor-pointer'},

                   {name:'transactionDate',index:'transactionDate', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:false},
                   {name:'transactionAmount',index:'transactionAmount', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                   {name:'balanceAmount',index:'balanceAmount', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:($scope.soa.currency==='AED'), formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                   {name:'balanceAmountAed',index:'balanceAmountAed', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:($scope.soa.currency!=='AED'), formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                   {name:'tcAmount',index:'tcAmount', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                   {name:'voyage',index:'voyage', width:100,align:"left", searchoptions:{sopt:['cn']},hidden:false},
                   {name:'pol',index:'pol', width:100,align:"left", searchoptions:{sopt:['cn']},hidden:false},
                   {name:'pod',index:'pod', width:100,align:"left", searchoptions:{sopt:['cn']},hidden:false},
                   {name:'sailingDate',index:'sailingDate', width:100, align:"right",searchoptions:{sopt:['cn']},hidden:false},
                   {name:'service',index:'service', width:100, align:"right",searchoptions:{sopt:['cn']},hidden:false},
                   {name:'ageInDays',index:'ageInDays', width:100, align:"right",searchoptions:{sopt:['cn']},hidden:false},
                   {name:'location',index:'location', width:100, align:"left",searchoptions:{sopt:['cn']}},
                   {name:'paymentcentername',index:'paymentcentername', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:false},
                    {name:'agentName',index:'agentName', width:140, align:"left",searchoptions:{sopt:['cn']},hidden:false},
               ],
            pager: "#soaConsolidatedPageinv",
            viewrecords: true,
            ignoreCase: true, 
            loadComplete: function () {
                var $grid = $('#soaCustomerGridinv');
                var credit = $grid.jqGrid('getCol', 'bcCredit', false, 'sum');
                var debit = $grid.jqGrid('getCol', 'bcDebit', false, 'sum');
                var difference = debit - credit;
            },
          
        }).jqGrid('setGridParam', { data : ListData }).trigger("reloadGrid");
        
    }
    
    
    $scope.populatesoaConsolidatedGridInvPCWiseOthers = function(ListData){
        debugger;
        var data=[];
        $("#soaConsolidatedGridinv").jqGrid({
            onCellSelect: function(rowid, iCol){
                var cm = jQuery("#soaConsolidatedGridinv").jqGrid("getGridParam", "colModel");
                var cellValue = jQuery("#soaConsolidatedGridinv").jqGrid("getCell", rowid, "referenceNo");
                var colName = cm[iCol];
                if(colName.name=="referenceNo"){
                    utilsService.reportVoucherPrint(cellValue);
                }
            },
            data: ListData,
            datatype: "local",
            multiboxonly: false,
            autowidth: true,
            height: '100%',
            rowList: [50, 100, 150, 300, 500, "1000000:All"], rowNum: 150,
            multiselect: true,
            loadonce: true,
            gridview:true,
            colNames:['Payer Code','Payer name','Transaction No.','Transaction Date','Inv Amt','TOTAL Amt','TOTAL Amt (AED)','TC Amount','Voyage','Pol','Pod','Sailing Date','Service','Age in Days','Country','Payment Center','Agent'],
            colModel:[
                    {name:'payerCode',index:'payerCode', width:100, align:"left",searchoptions:{sopt:['cn']}},
                    {name:'payerName',index:'payerName', width:200, align:"left",searchoptions:{sopt:['cn']},hidden:false},
                   {name:'referenceNo',index:'referenceNo', width:100, align:"left",searchoptions:{sopt:['cn']},classes: 'cursor-pointer'},

                   {name:'transactionDate',index:'transactionDate', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:false},
                   {name:'transactionAmount',index:'transactionAmount', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                   {name:'balanceAmount',index:'balanceAmount', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:($scope.soa.currency==='AED'), formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                   {name:'balanceAmountAed',index:'balanceAmountAed', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:($scope.soa.currency!=='AED'), formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                   {name:'tcAmount',index:'tcAmount', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:false, formatter: 'currency', formatoptions: { decimalSeparator: ".", thousandsSeparator: ",", decimalPlaces: 2 }},
                   {name:'voyage',index:'voyage', width:100,align:"left", searchoptions:{sopt:['cn']},hidden:false},
                   {name:'pol',index:'pol', width:100,align:"left", searchoptions:{sopt:['cn']},hidden:false},
                   {name:'pod',index:'pod', width:100,align:"left", searchoptions:{sopt:['cn']},hidden:false},
                   {name:'sailingDate',index:'sailingDate', width:100, align:"right",searchoptions:{sopt:['cn']},hidden:false},
                   {name:'service',index:'service', width:100, align:"right",searchoptions:{sopt:['cn']},hidden:false},
                   {name:'ageInDays',index:'ageInDays', width:100, align:"right",searchoptions:{sopt:['cn']},hidden:false},
                   {name:'location',index:'location', width:100, align:"left",searchoptions:{sopt:['cn']}},
                   {name:'paymentcentername',index:'paymentcentername', width:100, align:"left",searchoptions:{sopt:['cn']},hidden:false},
                    {name:'agentName',index:'agentName', width:140, align:"left",searchoptions:{sopt:['cn']},hidden:false},
               ],
            pager: "#soaConsolidatedPageinv",
            viewrecords: true,
            ignoreCase: true, 
            loadComplete: function () {
                var $grid = $('#soaCustomerGridinv');
                var credit = $grid.jqGrid('getCol', 'bcCredit', false, 'sum');
                var debit = $grid.jqGrid('getCol', 'bcDebit', false, 'sum');
                var difference = debit - credit;
            },
          
        }).jqGrid('setGridParam', { data : ListData }).trigger("reloadGrid");
        
    }
    
   

});