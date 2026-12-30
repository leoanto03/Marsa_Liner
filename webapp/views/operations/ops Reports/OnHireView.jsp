<style>
.equi-align{margin:0 !important;line-height:30px !important;}
.b-1x{border: 1px solid #b9e4de !important;border-right:0px !important;}
.br-0-x{border-right:1px  solid #b9e4de !important;}
.bt-0-x{border-top:0px !important;}
.bbt-1-x{border-bottom:1px solid #b9e4de !important;  margin-bottom: 0px !important;}
</style>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form">
   <%@include file="/views/layout/panel-header-form.jsp"%>
      <div class="panel-body">
    <form class="form-horizontal" name="OnHireForm"  >
    <div class="row padding-bottom-15">
     <div class="col-sm-12 col-md-12 col-lg-12">
      <fieldset>
      <div class="row">
        <div class="form-group col-md-3">
        <label class="col-md-5 control-label">Vessel Name</label>
        <div class="col-md-5">
         <label class="control-label">{{OnHire.vesselName}}</label>
       </div>
       </div>
        <div class="form-group col-md-3">
	        <label class="col-md-4 control-label">Voyage</label>
	        <div class="col-md-5">
	        <label class="control-label">{{OnHire.voyageId}}</label>
	        </div>
	       </div>
 			<div class="form-group col-md-4">
           <label  class="control-label col-md-4">Service</label>
           <div class="col-md-8">
            <label  class="control-label">{{OnHire.sectorName}}</label>
           </div>
          </div>
          <div class="form-group col-md-3">
           <label  class="control-label col-md-6">Place of OnHire</label>
           <div class="col-md-5">
            <label  class="control-label">{{OnHire.portId}}</label>
           </div>
          </div>
          </div>
      </fieldset>
     </div>
    </div>
    
    <div class="row padding-top-15 width_97 m-n-auto">
    <div class="col-sm-12 col-md-12 col-lg-6 b-1x" style="border-bottom:0px !important;">
      <fieldset>
     <div class="form-group bbt-1-x" style="height:28px;">
        <label class="col-md-6 control-label"></label>
        <label class="col-md-6 control-label"></label>
       </div>
      <div class="form-group br-0-x" style="height:27px;margin-bottom:0 !important;">
         <div class="col-md-6">
        <label class="control-label col-md-6"></label>
         <label class="control-label col-md-6"></label>
        </div>
         <div class="col-md-6">
        <label class="control-label col-md-6"></label>
         <label class="control-label col-md-6"></label>
        </div>
       </div>
    </fieldset>
    </div>
    <div class="col-sm-12 col-md-12 col-lg-6 b-1x" style="border-bottom:0px !important;">
    <fieldset>
     <div class="form-group bbt-1-x br-0-x">
        <label class="col-md-6 control-label br-0-x text-center">Bunker Qty</label>
        <label class="col-md-6 control-label text-center">Bunker Rate</label>
       </div>
      <div class="form-group " style="margin-bottom:0 !important;">
         <div class="col-md-6 br-0-x">
        <label class="control-label col-md-6 br-0-x text-center">FO Qty</label>
         <label class="control-label col-md-6 text-center">DO Qty</label>
        </div>
         <div class="col-md-6 br-0-x">
        <label class="control-label col-md-6 br-0-x text-center">FO Rate</label>
         <label class="control-label col-md-6 text-center">DO Rate</label>
        </div>
       </div>
    </fieldset>
    
    </div>
     


     <div class="col-sm-12 col-md-12 col-lg-6 padding-right-10 b-1x br-0-x">
      <fieldset>
      <div class="form-group bbt-1-x">
        <div class="col-md-6 br-0-x">
        <label class="control-label col-md-6 br-0-x">{{OnHire.bunkerOnHireFromQty}}</label>
        <label class="control-label col-md-6">{{OnHire.bunkerOnHireDoQty}}</label>
        </div>
          <div class="col-md-6">
        <label class="control-label col-md-6 br-0-x">{{OnHire.bunkerHireFromFo}}</label>
		<label class="control-label col-md-6">{{OnHire.bunkerHireFromDo}}</label>
       </div>
       </div>

         <div class="form-group bbt-1-x">
         <div class="col-md-6 br-0-x">
        <label class="control-label col-md-6 br-0-x">{{OnHire.bunkerOnHireFromFo}}</label>
        <label class="control-label col-md-6">{{OnHire.bunkerOnHireFromDo}}</label>
        </div>
        <div class="col-md-6">
        <label class="control-label col-md-6 br-0-x">{{OnHire.redeilveryFoQty}}</label>
        <label class="control-label col-md-6">{{OnHire.redeilveryDoQty}}</label>
        </div>
       </div>
       
       <div class="col-sm-12 col-md-12 col-lg-6 padding-left-10 b-1x">
      <fieldset>
        <div class="form-group bbt-1-x">
        <label class="col-md-4 control-label">On Hire</label>
        <div class="col-md-8">
        <label class="control-label ">{{OnHire.onHireFrom}}</label>
       </div>
       </div>
 	    <div class="form-group bbt-1-x">
           <label  class="control-label col-md-4">Redelivery</label>
           <div class="col-md-8">
            <label class="control-label ">{{OnHire.onHireTo}}</label>
           </div>
          </div>
          
       <div class="form-group bbt-1-x">
        <label class="control-label col-md-4">Reasons for On Hire</label>
        <div class="col-md-8">
         <label class="control-label" style="text-align: justify;">{{OnHire.reasonOnHire}}</label>
        </div>
       </div>
     
   </fieldset>
     </div>
       
    </fieldset>
     </div>
     
    </div>

 <div class="form-actions">
     <div class="row">
	      <div class="col-md-12">
	       <button class="btn btn-success" type="reset" ng-click="loadList()">
	        <i class="fa fa-arrow-left"></i>
	        Back to List
	       </button>
  			</div>
   	</div>
   	</div>

  	</form>
  	</div>

</div>
</div>
