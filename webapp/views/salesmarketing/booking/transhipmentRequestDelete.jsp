<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<style>
/* #bk_summary{height: 57px;} */
.ngdialog-content{
	width: 76% !important;
  bottom: 160px !important;
  margin: 0 auto !important;
}
.subcolor{
background: #42a5f5 !important;
color : #fff !important;
}
.text_nowrap{
white-space: nowrap;
}
.custom-color-1 .table-striped>tbody>tr>td,
.custom-color-1 .table-striped>tfoot>tr>th
 {
border: 1px solid #000;
border-bottom: 1px solid #000;
color: #1a1a1a;
}

.custom-color-1 .table-striped>thead>tr>th
{
border: 1px solid #000;
color: #fff;
border-bottom: 1px solid #000;
border-left: 1px solid #000;
border-top: black;
}

.table-bordered>thead>tr>th
{
 border: 1px solid #000;
 border-bottom: 1px solid #000;
 color: #1a1a1a;

}

 .table-bordered > tbody > tr > th
 {
 border: 1px solid #000;
 } 
 .table>tbody>tr>td, .table>tfoot>tr>td {
    padding: 4px 10px;
    font-size: 11px;
}
.table>thead>tr>th {
    padding: 0px 10px 0px 10px;
    font-size: 11px;
}
</style>
<script> 
$("#bk_summary").parent().css('padding','0px 0px 0px 0px');
$("#bk_summary").parent().css('vertical-align','bottom');
$("#slotheadertd").parent().css('padding','0px 0px 0px 0px');
</script>
<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
   <input type="hidden" value="${form_code}" id="form_code_id">
  <div class="panel-body">
   <form class="form-horizontal" name="bookingSummaryForm" role="form"  
   ng-submit= "getbookingSummaryReport(bookingSummaryForm,bookingSummary)" novalidate>
   
    <div class="row book-widget-row">
     <div class="col-sm-12 col-md-6 col-lg-6">
      <fieldset>
       <div class="form-group form-group-label-left">
        <label class="col-md-4 col-md-offset-1 control-label">Vessel</label>
          <div class="col-md-7 inputGroupContainer">
		 <label class="col-md-4 col-md-offset-4 text-right control-label">{{vessel}}</label>
	    </div>
       </div>
     
      </fieldset>
     </div>
     <div class="col-sm-12 col-md-6 col-lg-6">
      <fieldset>
       <div class="form-group form-group-label-left">
        <label class="col-md-4 col-md-offset-1 control-label  text-left">Voyage</label>
        <div class="col-md-7 inputGroupContainer">
       <label class="col-md-4 col-md-offset-4 text-right control-label">{{voyage}}</label>
     </div>
       </div>
      
      </fieldset>
     </div>
     
      <div class="col-md-12 col-md-4 col-lg-4 "></div>
     
    </div>
     	
 
  </div>
  
  
      
     
  <div class="table-responsive tr-fixed">
	  <table border=1 cellspacing=0 cellpadding=0
	             bordercolor="#808080"
	             class="table table-striped table-hover dataTable no-footer booksfixed">
		     <thead class="tr-thead dataTables-Main-Head">
		     	<tr ng-if="summaryReportList.length > 0">
		         <th class="width_6"  data-ng-repeat ="column in messageHeaderList" 
		          data-ng-class={hide:(!column.visible)}>{{column.title}}</th>
		         </tr>
		     </thead>
	     
	     	<tbody class="tr-tbody" ng-repeat="bookingSummary in summaryReportList" ng-init="$rowIndex = $index" ng-if="summaryReportList.length > 0">
		      <tr>
		       <td class="width_6 padding-number-align text-center "   data-ng-repeat ="column in messageHeaderList" 
		          data-ng-class={hide:(!column.visible)}>
		          <span ng-if="$index > 1 || ($index<=1 && (summaryReportList[$rowIndex].pol != summaryReportList[$rowIndex-1].pol || summaryReportList[$rowIndex].pod != summaryReportList[$rowIndex-1].pod))">{{bookingSummary[column.id]}}</span>
		          
		          </td>
		      </tr>
		    
	     	</tbody>
		    <tbody ng-repeat="bookingSummary in summaryReportList" ng-if="summaryReportList.length < 0">
		       <tr>
		       <td colspan="6" class="text-center">No Records Found</td>
		       </tr>
		    </tbody>
		  
	   </table>
   </div> <!-- /table-responsive -->
   
   
  	   
	  
   </form>
   
  </div>
 </div>
</div>
