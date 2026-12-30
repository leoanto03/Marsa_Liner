<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<style>

</style>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form " >
	<%@include file="/views/layout/panel-header-form.jsp"%>
   <div class="panel-body">
  <form name="classApprovalForm" method="post" class="form-horizontal" novalidate>
  <div>
   <div class="row book-widget-row">
   	<div class="col-md-12">
     <div class="form-group">
      <label class="col-sm-6 control-label text-right">Year</label>
      <label class="col-sm-1 control-label text-left"><select class="form-control input-sm" data-ng-model="classPeriodListDtl.year" ng-options="y for y in yearsListDrop"></select></label>
     </div>
    </div>
   </div>
	   <div class="table-responsive " style="border: 0px solid red">
    <table class="table table-striped b-t b-light table-hover dataTable no-footer" style="border: 0px solid Red">
     <thead class="dataTables-Main-Head">
      <tr>
       <th class="width_20" >Vessel Name</th>
       <th class="width_16" >Type</th>
       <th class="width_16" >No of Days</th>
       <th class="width_16" >Total Amount</th>
       <th class="width_16" >Class I & II</th>
        <th class="width_16" >Class III</th>
      </tr>
     </thead>
     <tbody class="dataTables-Main-Body">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objItem in rowCollection">
       <td class="width_8" data-ng-bind="objItem.vesselName"></td>
       <td class="width_5" data-ng-bind="objItem.ctype"></td>
       <td class="width_8">365</td>
       <td class="width_12 text-right" data-ng-bind="objItem.premium  | number : 2"></td>
       <td class="width_12 text-right " data-ng-bind="objItem.class1 | number : 2"></td> 
       <td class="width_12 text-right" data-ng-bind="objItem.class3 | number : 2"></td>
      </tr>
     </tbody>
    </table>
   </div>
   <br><br>
<!--    <div class="row book-widget-row">
   	<div class="col-md-12">
     <div class="form-group">
      <label class="col-sm-6 control-label text-right">Period</label>
      <div class="col-sm-2">
       <selectivity list="periodList" property="period"></selectivity>
      </div>
     </div>
    </div>
   </div> -->
   <div style="width: 100%">
   <div style="width:100%" align="center">
   <table class="table table-striped b-t b-light table-hover dataTable no-footer" style="border: 0px solid Red">
     <thead class="dataTables-Main-Head">
      <tr>
      <th class="width_3 text-center">Select</th>
       <th class="width_11 text-center">Vessel Name</th>
       <th class="width_10 text-center">Period</th>
       <th class="width_10 text-center">Date</th>
       <th class="width_8 text-center">Invoice No</th>
       <th class="width_5 text-center">Class I&II premium</th>
        <th class="width_5 text-center">Class III Premium</th>
        <th class="width_6 text-center">Class I</th>
        <th class="width_6 text-center">Class II</th>
        <th class="width_6 text-center">Class III</th>
        <th class="width_10 text-center">Instalment</th>
      </tr>
     </thead>
     <tbody class="dataTables-Main-Body">
	      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'">
	      <td class="text-center">
	      	<input type="checkbox" ng-model="classPeriodList.select">
	      </td>
	       <td class="width_8">
	       	<select class="form-control input-sm" id="vesselName" name="vesselName" data-ng-model="classPeriodListDtl.vesselName" ng-options="y for y in vesselNamelist"></select>
	       </td>
	       <td class="width_8">
	       	<selectivity list="periodList" property="classPeriodListDtl.period"></selectivity>
	       </td>
	       <td class="width_5">
	         <ng-bs3-datepicker data-ng-model="classPeriodListDtl.classDate" date-format="DD/MM/YYYY" name="date" friendly-name="Date" validation="required"/>
	       </td>       
	       <td>
	      		<input type="text" ng-model="classPeriodListDtl.invoiceNo" class="form-control">
	       </td>
	       <td class="text-right">{{classPeriodListDtl.class1}}</td>
	       <td class="text-right">{{classPeriodListDtl.class3}}</td>
	       <td>
				<input type="text" ng-model="classPeriodListDtl.class1Amount" class="form-control">
	       </td>
	       <td>
	       	 	<input type="text" ng-model="classPeriodListDtl.class2Amount" class="form-control">
	       	</td>
	       <td>
	       		<input type="text" ng-model="classPeriodListDtl.class3Amount" class="form-control">
	       </td>    
	       <td>
	       		<selectivity list="instalment" property="classPeriodListDtl.instalment"></selectivity>
	       </td>   
	      </tr>
      
      
      
 <!--      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objItem in classPeriodList" >
      <td class="text-center"><span ng-if="objItem.classApprovalDtlId==null"><label class="i-checks m-b-none"><input type="checkbox" ng-model="objItem.select" disabled="disabled"><i></i></label></span>
      	<span ng-if="objItem.classApprovalDtlId!=null && objItem.classApprovalDtlId!='' && objItem.status == 0"><label class="i-checks m-b-none"><input type="checkbox" ng-model="objItem.select"><i></i></label></span>
      	<span ng-if="objItem.classApprovalDtlId!=null && objItem.classApprovalDtlId!='' && objItem.status == 1"><label class="i-checks m-b-none"><input type="checkbox"  disabled="disabled" checked="checked"><i></i></label></span>
      </td>
       <td class="width_8" data-ng-bind="objItem.vesselName"></td>
       <td class="width_5"><span ng-if="objItem.status == 1"><ng-bs3-datepicker data-ng-model="objItem.classDate" date-format="DD/MM/YYYY"  ng-disabled="true"
         name="date" friendly-name="Date" validation="required"/></span>
         <span ng-if="objItem.status == 0"><ng-bs3-datepicker data-ng-model="objItem.classDate" date-format="DD/MM/YYYY" 
         name="date" friendly-name="Date" validation="required"/></span></td>
       <td>
       		<span ng-if="objItem.status == 0"><input type="text" ng-model="objItem.invoiceNo" class="form-control"></span>
      		<span ng-if="objItem.status == 1"><input type="text" ng-model="objItem.invoiceNo" class="form-control" ng-disabled="true"></span>
       </td>
       <td class="text-right" data-ng-bind="objItem.class1"></td>
       <td class="text-right" data-ng-bind="objItem.class3"></td>
       <td>
      	 <span ng-if="objItem.status == 0"><input type="text" ng-model="objItem.class1Amount" class="form-control"></span>
      	 <span ng-if="objItem.status == 1"><input type="text" ng-model="objItem.class1Amount" class="form-control" ng-disabled="true"></span>
       </td>
       <td>
       	 <span ng-if="objItem.status == 0"><input type="text" ng-model="objItem.class2Amount" class="form-control"></span>
      	 <span ng-if="objItem.status == 1"><input type="text" ng-model="objItem.class2Amount" class="form-control" ng-disabled="true"></span>
       	</td>
       <td>
       		<span ng-if="objItem.status == 0"><input type="text" ng-model="objItem.class3Amount" class="form-control"></span>
      	 <span ng-if="objItem.status == 1"><input type="text" ng-model="objItem.class3Amount" class="form-control" ng-disabled="true"></span>
      </td>
       
      </tr> -->
      
     </tbody>
    </table></div></div>
    </div> <!-- /row -->
  <div class="form-actions">
     <div class="row">
      <div class="row text-center">
      <!-- <div class="col-md-3 pull-right"> -->
       <button class="btn btn-success" type="button" ng-click="save()">
        <i class="fa fa-save"></i>
        Save
       </button>
      <!--  <button ng-model="add" class="btn btn-success"  class="btn btn-success" ng-click="fileUpload()">
            <i class="fa fa-upload"></i> File Upload
           </button> -->
       
       <!-- <button class="btn btn-success" type="button" ng-click="approve()">
        <i class="fa fa-save"></i>
        Approve
       </button> -->
       <!--  <button ng-if="!isUpdate" class="btn btn-info" type="button" ng-click="reset()">
        <i class="fa fa-undo"></i>
        Reset
       </button>   -->      
      </div>
     </div>
    </div></form>
   
   <%-- <footer class="panel-footer">
    <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
   </footer>
   </form> --%>
  </div> <!-- /panel-body -->
  
  
  
  
  
  
  
  
  
  
  
  <div class="row">
    	<div class="bold col-md-12 padding-top-20">&nbsp;&nbsp;Class I & II </div>
   	</div>
   	<div>
     <table class="table table-striped b-t b-light">
     <thead class="dataTables-Main-Head">
      <tr>
      <th class="width_3 text-center">Id</th>
       <th class="width_11 text-center">Vessel Name</th>
       <th class="width_10 text-center">Purchase Invoice No</th>
       <th class="width_10 text-center">Period</th>
       <th class="width_10 text-center">Date</th>
       <th class="width_8 text-center">Invoice No</th>
       <th class="width_5 text-center">Class I&II premium</th>
        <th class="width_6 text-center">Class I</th>
        <th class="width_6 text-center">Class II</th>
        <th class="width_10 text-center">Instalment</th>
        <th class="width_6 text-center">Action</th>
      </tr>
     </thead>   
      <tbody >
      	  <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="(index, row) in classITDtlPeriodList">
	      <td class="text-center">
	      	{{row.classApprovalDtlId}}
	      </td>
	       <td class="width_8">
	       	<!-- <select class="form-control input-sm" id="vesselName" name="vesselName" data-ng-model="classPeriodListDtl.vesselName" ng-options="y for y in vesselNamelist"></select> -->
	       	{{row.vesselName}}
	       </td>
	       <td>
	       	{{row.purchaseInvNo}}
	       </td>
	       <td class="width_8">
	       	<!-- <selectivity list="periodList" property="classPeriodListDtl.period"></selectivity> -->
	       	{{row.period}}
	       </td>
	       <td class="width_5">
	         <ng-bs3-datepicker data-ng-model="row.classDate" date-format="DD/MM/YYYY" name="date" friendly-name="Date" validation="required"/>
	       </td>       
	       <td>
	      		<input type="text" ng-model="row.invoiceNo" class="form-control">
	       </td>
	       	<td class="text-right">{{row.class3}}</td>
	       <td>
	       		<input type="text" ng-model="row.class1Amount" class="form-control">
	       </td>    
	       <td>
	       		<input type="text" ng-model="row.class2Amount" class="form-control">
	       </td> 
	       <td>
	       		<!-- <selectivity list="instalment" property="classPeriodListDtl.instalment"></selectivity> -->
	       		{{row.instalment}}
	       </td>   
	       <td class="td-actions text-center width_6 text-nowrap">
				<span style="display: inline-block; margin: 2px;">
					<i class="fa  fa-pencil text-success text input-sm" data-ng-click="updateRowC12(row)" title="Update"></i>
				</span>
				<span title="Approve"  class="edit-button  padding-right-5 ng-scope" data-ng-click="approve(row)">
		      		<i class="fa  fa-check-circle text-dark text"></i>
		        </span>
		        <span title="send Mail" class="tool-tip-span font-blue padding-right-5 ng-scope" data-ng-click="sendMail(row)" >
		      		<i class="fa  fa-inbox text-dark text"></i>
		        </span>
		   </td> 
	      </tr>
      </tbody>
     </table>     
    </div>
  
  
  
  
  
  
  
  
  
  <div class="row">
    	<div class="bold col-md-12 padding-top-20">&nbsp;&nbsp;Class III </div>
   	</div>
   	<div>
     <table class="table table-striped b-t b-light">
     <thead class="dataTables-Main-Head">
      <tr>
      <th class="width_3 text-center">Id</th>
       <th class="width_11 text-center">Vessel Name</th>
       <th class="width_10 text-center">Purchase Invoice No</th>
       <th class="width_10 text-center">Period</th>
       <th class="width_10 text-center">Date</th>
       <th class="width_8 text-center">Invoice No</th>
        <th class="width_5 text-center">Class III Premium</th>
        <th class="width_6 text-center">Class III</th>
        <th class="width_10 text-center">Instalment</th>
        <th class="width_6 text-center">Action</th>
      </tr>
     </thead>   
      <tbody >
      	 <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="(index, row) in classTDtlPeriodList">
	      <td class="text-center">
	      	{{row.classApprovalDtlId}}
	      </td>
	       <td class="width_8">
	       	<!-- <select class="form-control input-sm" id="vesselName" name="vesselName" data-ng-model="classPeriodListDtl.vesselName" ng-options="y for y in vesselNamelist"></select> -->
	       	{{row.vesselName}}
	       </td>
	       <td>
	       	{{row.purchaseInvNo}}
	       </td>
	       <td class="width_8">
	       	<!-- <selectivity list="periodList" property="classPeriodListDtl.period"></selectivity> -->
	       	{{row.period}}
	       </td>
	       <td class="width_5">
	         <ng-bs3-datepicker data-ng-model="row.classDate" date-format="DD/MM/YYYY" name="date" friendly-name="Date" validation="required"/>
	       </td>       
	       <td>
	      		<input type="text" ng-model="row.invoiceNo" class="form-control">
	       </td>
	       	<td class="text-right">{{row.class3}}</td>
	       <td>
	       		<input type="text" ng-model="row.class3Amount" class="form-control">
	       </td>    
	       <td>
	       		<!-- <selectivity list="instalment" property="classPeriodListDtl.instalment"></selectivity> -->
	       		{{row.instalment}}
	       </td>  
	       <td class="td-actions text-center width_6 text-nowrap">
				<span style="display: inline-block; margin: 2px;">
					<i class="fa  fa-pencil text-success text input-sm" data-ng-click="updateRowC3(row)" title="Update"></i>
				</span>
				<span title="Approve"  class="edit-button  padding-right-5 ng-scope" data-ng-click="approve(row)">
		      		<i class="fa  fa-check-circle text-dark text"></i>
		        </span>
		        <span title="send Mail" class="tool-tip-span font-blue padding-right-5 ng-scope" data-ng-click="sendMail(row)" >
		      		<i class="fa  fa-inbox text-dark text"></i>
		        </span>
		   </td> 
	      </tr>
      </tbody>
     </table>     
    </div>
  
  
  <!-- wrapper-md -->
 </div>
 <!-- Panel Body close -->
</div>
 
