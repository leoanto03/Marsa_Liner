<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
			<input type="hidden" value="${form_code}" id="form_code_id">
		  <div class="panel-body">
   <form class="form-horizontal" name="userMasterForm" role="form">
    <!-- Show Copy Wizard 1 -->
   <div class="row " ng-hide="showCopyWizard">
   <!--   <div class="col-md-4">
     <fieldset>
      <div class="form-group">
      
       <label class="col-md-4 control-label">
        	Mode
        <span style="color: red;">*</span>
       </label>
      <div class="col-md-8" > 
     <div class="col-md-8 no-padding padding-top-5 padding-left-5" >
         <selectivity list="modeList" ng-model="invoiceDraft.mode" property="invoiceDraft.mode" name="mode"
         friendly-name="Mode"></selectivity>
        <br>
        <br>
        <br>
         
       </div>
      </div>
      </fieldset>
     </div> -->
     <div class="col-md-4">
      <div class="form-group">
       <label class="col-md-4 control-label">Invoice Type<span style="color: red;">*</span></label>
       
       <div class="col-md-8">
         
           <selectivity list="salesTypeList" ng-model="invoiceDraft.invoiceType" property="invoiceDraft.invoiceType" name="invoiceType"
         friendly-name="Invoice Type"></selectivity> 
          
       </div>
      </div>
     </div>
      <div class="col-md-4">
      <div class="form-group">
       <label class="col-md-4 control-label">Invoice No<span style="color: red;">*</span></label>
       <div class="col-md-8">
         
       <input type="text" ng-model="invoiceDraft.invoiceNo" class="form-control input-sm text-left" property="invoiceDraft.invoiceNo" name="invoiceNo"
         friendly-name="Invoice No">
       </div>
      </div>
     </div>
     
      <div class="col-md-4">
             <div class="col-md-8">
      
         <button class="btn btn-success" type="submit" ng-click="getSearchList(invoiceDraft)" 	>
        <i class="fa fa-search"></i>
        Search
       </button>
            </div> 
       
     </div> 
<!--       <div class="col-xs-12 col-sm-3  pull-left width_17 padding-left-0 padding-right-0">
  <div class="dataTables_filter">
   <label>
    <span class="input-group-addon input-sm">
     <i class="glyphicon glyphicon-search"></i>
    </span>
    <input type="search" data-st-search="" class="form-control input-sm" placeholder="Search">
   </label>
  </div>
 </div> -->
    </div>
    
    
  <!--   <div class="form-actions">
     <div class="row">
      <div class="col-md-12">
       <button class="btn btn-success" type="submit" ng-click="getSearchList(invoiceDraft)" 	>
        <i class="fa fa-search"></i>
        Search
       </button>
       
       
      </div>
     </div>
    </div> -->
	
<%-- <!-- <div class="breadcrumb-wrapper ng-scope">
 --> <div class="panel panel-default panel-default-list" st-table="displayedCollection" st-safe-src="rowCollection">
 
   <%@include file="/views/templates/panel-header.jsp"%>

<!--   <div class="panel-body float-left padding-10" style="width:100%"> -->
   <div class="table-responsive" style=" border: 1px solid yellow;">
    <table class="table table-striped table-hover dataTable no-footer">
     <thead class="dataTables-Main-Head" style="background-color: yellow;">
      <tr>
<!--        <th class="width_1"> -->
<!--         <label class="i-checks m-b-none"> -->
<!--          <input type="checkbox" name="post[]"> -->
<!--          <i></i> -->
<!--         </label> -->
<!--        </th> -->
       <th class=" width_20">Voucher No</th>
       <th class=" width_20" >Party Name</th>
        <th class=" width_20">Invoice No</th>
         <th class=" width_20" >Amount</th>
          <th class=" width_20">Amount(USD)</th>
          <th class=" width_20" >Invoice Amount</th>
           <th class=" width_20" >Alloted Date</th>
                  <th class=" width_20" >Alloted By</th>
       

      </tr>
     </thead>
     <tbody class="dataTables-Main-Body">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objTranslationItem in displayedCollection">

       <td>{{objTranslationItem.voucherNo}}</td>
              <td>{{objTranslationItem.partyName}}</td>
       
              <td>{{objTranslationItem.invoiceNo}}</td>
       
              <td>{{objTranslationItem.localAmount}}</td>
       
              <td>{{objTranslationItem.usdAmount}}</td>
       
              <td>{{objTranslationItem.invoiceAmount}}</td>
              <td>{{objTranslationItem.allotedDate}}</td>
                     <td>{{objTranslationItem.allotedBy}}</td>
       
      
      </tr>
     </tbody>
    </table>
   </div>
   <footer class="panel-footer" style="padding:0px;">
    <%@include file="/views/templates/panel-footer.jsp"%>
   </footer>
 <!--  </div> -->
  <!-- end widget content -->
 </div> --%>
<!-- </div>
 -->
 <br>
      <legend></legend>
 
 
 <div class="row " ng-hide="showCopyWizard">
   <!--   <div class="col-md-4">
     <fieldset>
      <div class="form-group">
      
       <label class="col-md-4 control-label">
        	Mode
        <span style="color: red;">*</span>
       </label>
      <div class="col-md-8" > 
     <div class="col-md-8 no-padding padding-top-5 padding-left-5" >
         <selectivity list="modeList" ng-model="invoiceDraft.mode" property="invoiceDraft.mode" name="mode"
         friendly-name="Mode"></selectivity>
        <br>
        <br>
        <br>
         
       </div>
      </div>
      </fieldset>
     </div> -->
  
 
      <div class="col-md-2">
      <div class="form-group">
       <label class="col-md-5 control-label">Particulars<span style="color: red;">(GL)</span></label>
       <div class="col-md-7">
         
       <input type="text" ng-model="invoiceDraft.particulars" class="form-control input-sm text-left" property="invoiceDraft.particulars"
        name="particulars"
         friendly-name="Particulars">
       </div>
      </div>
     </div>
     
      <div class="col-md-2">
             <div class="col-md-7">
      
         <button class="btn btn-success" type="submit" ng-click="getList(invoiceDraft)" 	>
        <i class="fa fa-search"></i>
        Search
       </button>
            </div> 
            
       
     </div> 
       <div class="col-md-2">
      
      			    <div class="btn btn-primary"  data-ng-click="exportExcel()"style="
    margin-left: -60%;
">
       <span class="fa fa-file-excel-o"> </span> Export to Excel
       <a id="customerExport" stype="display:none"
					href="filePath/GLDetails.xls" download="GLDetails.xls"></a>
					
      </div>
            
       
     </div>
     
 
        <div class="col-md-2">
      <div class="form-group">
       <label class="col-md-4 control-label">GL Datas<span style="color: red;">(GL)</span></label>
       <div class="col-md-8">
         
       <input type="text" ng-model="invoiceDraft.particulars1" class="form-control input-sm text-left" property="invoiceDraft.particulars1"
        name="particulars"
         friendly-name="Particulars">
       </div>
      </div>
     </div>
     
      <div class="col-md-2">
     <div class="form-group">
										<label for="inputPassword" class="control-label col-md-4">From
											Date <span style="color: red;">*</span>
										</label>
										<div class="col-md-7">
											<ng-bs3-datepicker
												data-ng-model="invoiceDraft.formdate"
												id="formdate" name="formdate"
												form-name="purchaseInvoiceForm"
												friendly-name="PurchaseInvoice Date" validation="required" />
										</div>
									</div>
										</div>
										
										     <div class="col-md-2">
     <div class="form-group">
										<label for="inputPassword" class="control-label col-md-4">To
											Date <span style="color: red;">*</span>
										</label>
										<div class="col-md-7">
											<ng-bs3-datepicker
												data-ng-model="invoiceDraft.todate"
												id="todate" name="todate"
												form-name="purchaseInvoiceForm"
												friendly-name="PurchaseInvoice Date" validation="required" />
										</div>
									</div>
										</div>
     
      <div class="col-md-1"  style="margin-left:65%;">
             <div class="col-md-2">
      
         <button class="btn btn-success" type="submit" ng-click="getList1(invoiceDraft)" 	>
        <i class="fa fa-search"></i>
        Search
       </button>
            </div> 
            
       
     </div> 
       <div class="col-md-2">
      
      			    <div class="btn btn-primary"  data-ng-click="exportExcel1()"style="
   
">
       <span class="fa fa-file-excel-o"> </span> Export to Excel
       <a id="customerExport" stype="display:none"
					href="filePath/GLDetails.xls" download="GLDetails.xls"></a>
					
      </div>
            
       
     </div>
     
     
    
    
    
    
     </div>
     
<!--       <div class="col-xs-12 col-sm-3  pull-left width_17 padding-left-0 padding-right-0">
  <div class="dataTables_filter">
   <label>
    <span class="input-group-addon input-sm">
     <i class="glyphicon glyphicon-search"></i>
    </span>
    <input type="search" data-st-search="" class="form-control input-sm" placeholder="Search">
   </label>
  </div>
 </div> -->
    </div>
    <br>
<div class="breadcrumb-wrapper ng-scope" ng-if="details1">
      <legend>Invoice Allocation Details</legend>

 <div class="panel panel-default panel-default-list"
  st-table="displayedCollection" st-safe-src="rowCollection">
 
<%--    <%@include file="/views/templates/panel-header.jsp"%>
 --%>
  <div class="panel-body float-left padding-10" style="width:100%">
   <div class="table-responsive" style=" border: 1px solid yellow;">
    <table class="table table-striped table-hover dataTable no-footer">
     <thead class="dataTables-Main-Head" style="background-color: yellow;">
      <tr>
<!--        <th class="width_1"> -->
<!--         <label class="i-checks m-b-none"> -->
<!--          <input type="checkbox" name="post[]"> -->
<!--          <i></i> -->
<!--         </label> -->
<!--        </th> -->
       <th class=" width_20">Voucher No</th>
       <th class=" width_20" >Party Name</th>
        <th class=" width_20">Invoice No</th>
         <th class=" width_20" >Amount</th>
          <th class=" width_20">Amount(USD)</th>
          <th class=" width_20" >Invoice Amount</th>
           <th class=" width_20" >Alloted Date</th>
                  <th class=" width_20" >Alloted By</th>
       

      </tr>
     </thead>
     <tbody class="dataTables-Main-Body">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objTranslationItem in displayedCollection">

       <td>{{objTranslationItem.voucherNo}}</td>
              <td>{{objTranslationItem.partyName}}</td>
       
              <td>{{objTranslationItem.invoiceNo}}</td>
       
              <td>{{objTranslationItem.localAmount | number:2}}</td>
       
              <td>{{objTranslationItem.usdAmount | number:2}}</td>
       
              <td>{{objTranslationItem.invoiceAmount | number:2}}</td>
              <td>{{objTranslationItem.allotedDate}}</td>
                     <td>{{objTranslationItem.allotedBy}}</td>
       
      
      </tr>
     </tbody>
    </table>
   </div>

  </div>
  
 <footer class="panel-footer panel-footer-list">
    <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
			</footer>
  <!-- end widget content -->
 </div>
</div>
    
    
    <div class="breadcrumb-wrapper ng-scope" ng-if="details2">
          <legend>General Ledger Details</legend>
    
 <div class="panel panel-default panel-default-list"
  st-table="displayedCollection1" st-safe-src="rowCollection1">
 
<%--    <%@include file="/views/templates/panel-header.jsp"%>
 --%>
  <div class="panel-body float-left padding-10" style="width:100%">
   <div class="table-responsive" style=" border: 1px solid yellow;">
    <table class="table table-striped table-hover dataTable no-footer">
     <thead class="dataTables-Main-Head" style="background-color: yellow;">
      <tr>
<!--        <th class="width_1"> -->
<!--         <label class="i-checks m-b-none"> -->
<!--          <input type="checkbox" name="post[]"> -->
<!--          <i></i> -->
<!--         </label> -->
<!--        </th> -->
       <th class=" width_10">Particulars</th>
       <th class=" width_10" >Date</th>
        <th class=" width_10">Account Head</th>
         <th class=" width_10" >Sub Group Code</th>
          <th class=" width_10">Sub Account Name</th>
          <th class=" width_10" >Credit</th>
           <th class=" width_10" >Debit</th>
<!--                   <th class=" width_10" >Auto Postings</th>
 -->                   <th class=" width_10" >Company Name</th>
       

      </tr>
     </thead>
     <tbody class="dataTables-Main-Body">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objTranslationItem in displayedCollection1">

       <td>{{objTranslationItem.particulars}}</td>
              <td>{{objTranslationItem.glDate}}</td>
       
              <td>{{objTranslationItem.accthead}}</td>
       
              <td>{{objTranslationItem.subGroup}}</td>
       
              <td>{{objTranslationItem.subAccountName}}</td>
       
              <td>{{objTranslationItem.credit | number:2}}</td>
              <td>{{objTranslationItem.debit | number:2}}</td>
              
<!--               <td>{{objTranslationItem.autopostings}}</td>
 -->               <td>{{objTranslationItem.company}}</td>
       
      
      </tr>
     </tbody>
    </table>
   </div>

  </div>
  
 <footer class="panel-footer panel-footer-list">
    <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
			</footer>
  <!-- end widget content -->
 </div>
</div>

    <div class="breadcrumb-wrapper ng-scope" ng-if="details3">
          <legend>General Ledger Details</legend>
    
 <div class="panel panel-default panel-default-list"
  st-table="displayedCollection1" st-safe-src="rowCollection1">
 
<%--    <%@include file="/views/templates/panel-header.jsp"%>
 --%>
  <div class="panel-body float-left padding-10" style="width:100%">
   <div class="table-responsive" style=" border: 1px solid yellow;">
    <table class="table table-striped table-hover dataTable no-footer">
     <thead class="dataTables-Main-Head" style="background-color: yellow;">
      <tr>
<!--        <th class="width_1"> -->
<!--         <label class="i-checks m-b-none"> -->
<!--          <input type="checkbox" name="post[]"> -->
<!--          <i></i> -->
<!--         </label> -->
<!--        </th> -->
       <th class=" width_10">LEDEGR DATE</th>
       <th class=" width_10" >ACCOUNT HEAD</th>
       <th class=" width_10" >A/C HEAD NAME</th>
        <th class=" width_10">PARTICULARS</th>
         <th class=" width_10" >DEBIT</th>
          <th class=" width_10">CREDIT</th>
          <th class=" width_10" >SUB GROUP CODE</th>
           <th class=" width_10" >CURRENCY</th>
                  <th class=" width_10" >EX RATE</th>
        <th class=" width_10" >LOCAL DT</th>
 <th class=" width_10" >LOCAL CR</th>
 <th class=" width_10" >SL NO</th>
 <th class=" width_10" >COMPANY CODE</th>
   <th class=" width_10" >SHORT NAME</th>
            <th class=" width_10" >COMPANY NAME</th>
  <th class=" width_10" >SUB A/C CODE</th>
      <th class=" width_10" >SUPPLIER</th>
  <th class=" width_10" >VENDOR NAME</th>
   <th class=" width_10" >CUSTOMER</th>
                    <th class=" width_10" >PAYER NAME</th>
                        <th class=" width_10" >MLO NAME</th>
   <th class=" width_10" >PARTY INV NO</th>
    <th class=" width_10" >PARTY INV DT</th>
     <th class=" width_10" >VOYAGE</th>
  <th class=" width_10" >VESSEL</th>
      <th class=" width_10" >VESSEL NAME</th>
    <th class=" width_10" >SECTOR</th>
     <th class=" width_10" >SECTOR NAME</th>
   <th class=" width_10" >NARRATION</th>
      <th class=" width_10" >PORT CODE</th>
         <th class=" width_10" >AGENT</th>
           
                  <th class=" width_10" >ALLOCATED TO</th>
                     <th class=" width_10" >ALLOCATED TO2</th>
      
                
                        
                               
    
      </tr>
     </thead>
     <tbody class="dataTables-Main-Body">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objTranslationItem in displayedCollection1">

       <td>{{objTranslationItem.ledger_dt}}</td>
              <td>{{objTranslationItem.account_head}}</td>
                      <td>{{objTranslationItem.acct_head_name}}</td>
              <td>{{objTranslationItem.particulars}}</td>
                          <td>{{objTranslationItem.debit | number:2}}</td>
       <td>{{objTranslationItem.credit}}</td>
              <td>{{objTranslationItem.sub_group_code}}</td>
              <td>{{objTranslationItem.currency_code}}</td>
             <td>{{objTranslationItem.conversion_rate}}</td>
       <td>{{objTranslationItem.local_debit | number:2}}</td>
             <td>{{objTranslationItem.local_credit | number:2}}</td>
                   <td>{{objTranslationItem.sl_no}}</td>
                         <td>{{objTranslationItem.company_code}}</td>
                               <td>{{objTranslationItem.short_name}}</td>
                   <td>{{objTranslationItem.company_name}}</td>
                               <td>{{objTranslationItem.sub_account_code}}</td>
                                   <td>{{objTranslationItem.supplier_code}}</td>
                                      <td>{{objTranslationItem.vendor_name}}</td>
                                             <td>{{objTranslationItem.customer_code}}</td>
                           <td>{{objTranslationItem.payer_name}}</td>
                             <td>{{objTranslationItem.mlo_name}}</td>
       <td>{{objTranslationItem.party_inv_no}}</td>
       <td>{{objTranslationItem.party_inv_dt}}</td>
       <td>{{objTranslationItem.voyage_code}}</td>
       <td>{{objTranslationItem.vessel_code}}</td>
       <td>{{objTranslationItem.vessel_name}}</td>
       <td>{{objTranslationItem.sector_code}}</td>
        <td>{{objTranslationItem.sector_name}}</td>
       <td>{{objTranslationItem.narration}}</td>
       <td>{{objTranslationItem.port_code}}</td>
       <td>{{objTranslationItem.agent_code}}</td>
                <td>{{objTranslationItem.allocated_to}}</td>
          <td>{{objTranslationItem.allocated_to2}}</td>

                               
      </tr>
     </tbody>
    </table>
   </div>

  </div>
  
 <footer class="panel-footer panel-footer-list">
    <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
			</footer>
  <!-- end widget content -->
 </div>
</div>

    </div>
	</div> <!-- /panel-default -->
   </div> <!-- /wrapper-md -->
   

