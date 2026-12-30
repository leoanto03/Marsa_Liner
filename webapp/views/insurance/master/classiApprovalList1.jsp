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
      <label class="col-sm-6 control-label text-left">{{year}}</label>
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
   <div class="row book-widget-row">
   	<div class="col-md-12">
     <div class="form-group">
      <label class="col-sm-6 control-label text-right">Period</label>
      <div class="col-sm-2">
       <selectivity list="periodList" property="period"></selectivity>
      </div>
     </div>
    </div>
   </div>
   <div style="width: 100%">
   <div style="width:100%" align="center">
   <table class="table table-striped b-t b-light table-hover dataTable no-footer" style="border: 0px solid Red">
     <thead class="dataTables-Main-Head">
      <tr>
      <th class="width_3 text-center">Select</th>
       <th class="width_11 text-center">Vessel Name</th>
       <th class="width_10 text-center">Date</th>
       <th class="width_8 text-center">Invoice No</th>
       <th class="width_5 text-center">Class I&II premium</th>
        <th class="width_5 text-center">Class III Premium</th>
        <th class="width_6 text-center">Class I</th>
        <th class="width_6 text-center">Class II</th>
        <th class="width_6 text-center">Class III</th>
      </tr>
     </thead>
     <tbody class="dataTables-Main-Body">
	      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'">
	      <td class="text-center">
	      	<input type="checkbox" ng-model="classPeriodList.select">
	      </td>
	       <td class="width_8">
	       	<select class="form-control input-sm" id="vesselName" name="vesselName" data-ng-model="classPeriodList.vesselName" ng-options="y for y in vesselNamelist"></select>
	       </td>
	       <td class="width_5">
	         <ng-bs3-datepicker data-ng-model="classPeriodList.classDate" date-format="DD/MM/YYYY" name="date" friendly-name="Date" validation="required"/>
	       </td>       
	       <td>
	      		<input type="text" ng-model="classPeriodList.invoiceNo" class="form-control">
	       </td>
	       <td class="text-right" data-ng-bind="classPeriodList.class1"></td>
	       <td class="text-right" data-ng-bind="classPeriodList.class3"></td>
	       <td>
				<input type="text" ng-model="classPeriodList.class1Amount" class="form-control">
	       </td>
	       <td>
	       	 	<input type="text" ng-model="classPeriodList.class2Amount" class="form-control">
	       	</td>
	       <td>
	       		<input type="text" ng-model="classPeriodList.class3Amount" class="form-control">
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
       
       <button class="btn btn-success" type="button" ng-click="approve()">
        <i class="fa fa-save"></i>
        Approve
       </button>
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
  
  <!-- wrapper-md -->
 </div>
 <!-- Panel Body close -->
</div>
